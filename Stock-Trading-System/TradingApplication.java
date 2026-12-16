import Data.Order;
import Data.Stock;
import Data.TradingAccount;
import Data.User;
import Enum.OrderType;
import Repository.OrderBook;
import Repository.StockMarket;
import Service.TradeService;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.IntFunction;

public class TradingApplication {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        testLostUpdatesOnDeposit();
        testNegativeBalanceOnConcurrentDebit();
        testConcurrentStockPriceUpdates();
        testPriceSlippageBetweenCreateAndExecute();
        testTryLockTimeoutCancellation();
        testMultipleOrdersWithVaryingTimeouts();
    }

    /**
     * Submits {@code taskCount} Runnables to a fixed thread pool and waits for all to finish.
     */
    private static void runConcurrently(int taskCount, int poolSize, IntFunction<Runnable> taskFactory)
            throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(poolSize);
        CountDownLatch startGate = new CountDownLatch(1);
        List<Future<?>> futures = new ArrayList<>(taskCount);

        try {
            for (int i = 0; i < taskCount; i++) {
                Runnable task = taskFactory.apply(i);
                futures.add(executor.submit(() -> {
                    try {
                        startGate.await();
                        task.run();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    }
                }));
            }
            startGate.countDown();
            for (Future<?> future : futures) {
                future.get();
            }
        } finally {
            executor.shutdown();
        }
    }

    private static void testLostUpdatesOnDeposit() throws InterruptedException, ExecutionException {
        User user = new User(UUID.randomUUID(), "Alice", 28);
        TradingAccount account = new TradingAccount(user, 0.0);

        int taskCount = 10;
        int depositsPerTask = 10_000;
        double amountPerDeposit = 10.0;

        runConcurrently(taskCount, taskCount, i -> () -> {
            for (int j = 0; j < depositsPerTask; j++) {
                account.deposit(amountPerDeposit);
            }
        });

        double expected = taskCount * depositsPerTask * amountPerDeposit;
        System.out.println("=== Lost Update Test (10 tasks x 10,000 deposits of 10.0) ===");
        System.out.println("Expected balance: " + expected);
        System.out.println("Actual balance:   " + account.getBalance());
        System.out.println("Lost amount:      " + (expected - account.getBalance()));
    }

    private static void testNegativeBalanceOnConcurrentDebit() throws InterruptedException, ExecutionException {
        User user = new User(UUID.randomUUID(), "Bob", 30);
        TradingAccount account = new TradingAccount(user, 1000.0);

        int taskCount = 10;
        runConcurrently(taskCount, taskCount, i -> () -> account.debit(800.0));

        System.out.println("\n=== Check-Then-Act Test (Balance=1000, 10 tasks debit 800) ===");
        System.out.println("Expected minimum balance: >= 0.0 (only 1 debit should succeed -> 200.0)");
        System.out.println("Actual balance:           " + account.getBalance());
    }

    private static void testConcurrentStockPriceUpdates() throws InterruptedException, ExecutionException {
        StockMarket market = new StockMarket();
        OrderBook orderBook = new OrderBook();
        TradeService tradeService = new TradeService(market, orderBook);

        Stock apple = new Stock("AAPL", "Apple", 100.0);
        market.addStock(apple);

        int buyerCount = 500;
        int poolSize = 32;

        runConcurrently(buyerCount, poolSize, i -> {
            User user = new User(UUID.randomUUID(), "Buyer-" + i, 25);
            TradingAccount account = new TradingAccount(user, 10_000.0);
            return () -> {
                Order order = tradeService.createOrder(account, "AAPL", 1, OrderType.BUY);
                tradeService.executeTrade(order);
            };
        });

        double expectedPrice = 100.0 * Math.pow(1.005, buyerCount);
        System.out.println("\n=== Stock Price Race Test (500 concurrent BUY orders of 1 AAPL, 32-thread pool) ===");
        System.out.println("Expected price: " + String.format("%.2f", expectedPrice));
        System.out.println("Actual price:   " + String.format("%.2f", apple.getPrice()));
    }

    private static void testPriceSlippageBetweenCreateAndExecute() {
        StockMarket market = new StockMarket();
        OrderBook orderBook = new OrderBook();
        TradeService tradeService = new TradeService(market, orderBook);

        Stock apple = new Stock("AAPL", "Apple", 100.0);
        market.addStock(apple);

        TradingAccount aliceAccount = new TradingAccount(new User(UUID.randomUUID(), "Alice", 28), 100.0);
        TradingAccount bobAccount = new TradingAccount(new User(UUID.randomUUID(), "Bob", 30), 10_000.0);

        // 1. Alice creates order when AAPL is 100.0 (passes validation!)
        Order aliceOrder = tradeService.createOrder(aliceAccount, "AAPL", 1, OrderType.BUY);

        // 2. Before Alice's order executes, Bob buys 20 AAPL -> price jumps to 110.0
        Order bobOrder = tradeService.createOrder(bobAccount, "AAPL", 20, OrderType.BUY);
        tradeService.executeTrade(bobOrder);

        // 3. Now Alice's order executes -> fails because price changed to 110.0!
        System.out.println("\n=== Price Slippage Test (Create vs Execute Gap) ===");
        System.out.println("AAPL price when Alice created order: 100.00");
        System.out.println("AAPL price after Bob executed:       " + String.format("%.2f", apple.getPrice()));
        try {
            tradeService.executeTrade(aliceOrder);
        } catch (IllegalStateException e) {
            System.out.println("Alice order failed with: " + e.getMessage());
            System.out.println("Alice order status:      " + aliceOrder.getStatus());
        }
    }

    private static void testTryLockTimeoutCancellation() throws InterruptedException, ExecutionException {
        StockMarket market = new StockMarket();
        OrderBook orderBook = new OrderBook();
        TradeService tradeService = new TradeService(market, orderBook);

        Stock apple = new Stock("AAPL", "Apple", 100.0);
        market.addStock(apple);

        TradingAccount slowHolder = new TradingAccount(new User(UUID.randomUUID(), "Slow", 30), 10_000.0);
        TradingAccount fastBuyer = new TradingAccount(new User(UUID.randomUUID(), "Fast", 25), 10_000.0);

        AtomicInteger timedOutCount = new AtomicInteger(0);
        AtomicInteger filledCount = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(2);
        try {
            // Thread 1 holds AAPL lock for 150ms (simulating slow trade)
            Future<?> slowFuture = executor.submit(() -> {
                apple.getTradeLock().lock();
                try {
                    Thread.sleep(150);
                    Order order = tradeService.createOrder(slowHolder, "AAPL", 1, OrderType.BUY);
                    tradeService.executeTrade(order);
                    filledCount.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    apple.getTradeLock().unlock();
                }
            });

            // Small delay so slowFuture acquires lock first, then fastBuyer tries with 30ms timeout
            Thread.sleep(20);
            Future<?> fastFuture = executor.submit(() -> {
                try {
                    tradeService.placeAndExecuteOrder(fastBuyer, "AAPL", 1, OrderType.BUY, 30);
                    filledCount.incrementAndGet();
                } catch (IllegalStateException e) {
                    timedOutCount.incrementAndGet();
                    System.out.println("\n=== ReentrantLock tryLock(30ms) Timeout Test ===");
                    System.out.println("Fast buyer outcome: " + e.getMessage());
                }
            });

            slowFuture.get();
            fastFuture.get();
        } finally {
            executor.shutdown();
        }

        System.out.println("Filled orders:    " + filledCount.get() + " | Timed-out (cancelled): " + timedOutCount.get());
        System.out.println("AAPL final price: " + String.format("%.2f", apple.getPrice()));
    }

    private static void testMultipleOrdersWithVaryingTimeouts() throws InterruptedException, ExecutionException {
        StockMarket market = new StockMarket();
        OrderBook orderBook = new OrderBook();
        TradeService tradeService = new TradeService(market, orderBook);

        Stock apple = new Stock("AAPL", "Apple", 100.0);
        market.addStock(apple);

        long[] timeoutsMs = { 20, 20, 20, 80, 80, 300, 300, 300, 300 };
        AtomicInteger filledCount = new AtomicInteger(0);
        AtomicInteger timedOutCount = new AtomicInteger(0);

        ExecutorService executor = Executors.newFixedThreadPool(10);
        List<Future<?>> futures = new ArrayList<>();

        try {
            // Task 0: holds AAPL lock for 120ms, then executes 1 BUY
            TradingAccount slowAccount = new TradingAccount(new User(UUID.randomUUID(), "Slow", 30), 10_000.0);
            Runnable slowTask = () -> {
                apple.getTradeLock().lock();
                try {
                    Thread.sleep(120);
                    Order order = tradeService.createOrder(slowAccount, "AAPL", 1, OrderType.BUY);
                    tradeService.executeTrade(order);
                    filledCount.incrementAndGet();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                } finally {
                    apple.getTradeLock().unlock();
                }
            };
            futures.add(executor.submit(slowTask));

            // Small pause so slowTask grabs the lock first
            Thread.sleep(15);

            System.out.println("\n=== Multiple Orders with Varying tryLock Timeouts (Runnable-only) ===");
            for (int i = 0; i < timeoutsMs.length; i++) {
                int orderNum = i + 1;
                long timeout = timeoutsMs[i];
                TradingAccount buyer = new TradingAccount(new User(UUID.randomUUID(), "Buyer-" + orderNum, 25), 10_000.0);

                Runnable orderTask = () -> {
                    try {
                        Order order = tradeService.placeAndExecuteOrder(buyer, "AAPL", 1, OrderType.BUY, timeout);
                        filledCount.incrementAndGet();
                        System.out.println("  [Order-" + orderNum + " | timeout=" + timeout + "ms] -> FILLED (id="
                                + order.getOrderId() + ")");
                    } catch (IllegalStateException e) {
                        timedOutCount.incrementAndGet();
                        System.out.println("  [Order-" + orderNum + " | timeout=" + timeout + "ms] -> CANCELLED (timed out)");
                    }
                };
                futures.add(executor.submit(orderTask));
            }

            for (Future<?> f : futures) {
                f.get();
            }
        } finally {
            executor.shutdown();
        }

        double expectedPrice = 100.0 * Math.pow(1.005, filledCount.get());
        System.out.println("Summary -> Filled: " + filledCount.get()
                + " | Timed out: " + timedOutCount.get()
                + " | Expected price: " + String.format("%.2f", expectedPrice)
                + " | Actual price: " + String.format("%.2f", apple.getPrice()));
    }
}
