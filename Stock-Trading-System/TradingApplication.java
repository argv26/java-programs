import Data.TradingAccount;
import Data.User;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CountDownLatch;

public class TradingApplication {
    public static void main(String[] args) throws InterruptedException {
        testLostUpdatesOnDeposit();
        testNegativeBalanceOnConcurrentDebit();
    }

    private static void testLostUpdatesOnDeposit() throws InterruptedException {
        User user = new User(UUID.randomUUID(), "Alice", 28);
        TradingAccount account = new TradingAccount(user, 0.0);

        int threadCount = 10;
        int depositsPerThread = 10_000;
        double amountPerDeposit = 10.0;

        CountDownLatch startGate = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            Thread t = new Thread(() -> {
                try {
                    startGate.await();
                    for (int j = 0; j < depositsPerThread; j++) {
                        account.deposit(amountPerDeposit);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            threads.add(t);
            t.start();
        }

        startGate.countDown();
        for (Thread t : threads) {
            t.join();
        }

        double expected = threadCount * depositsPerThread * amountPerDeposit;
        System.out.println("=== Lost Update Test (10 threads x 10,000 deposits of 10.0) ===");
        System.out.println("Expected balance: " + expected);
        System.out.println("Actual balance:   " + account.getBalance());
        System.out.println("Lost amount:      " + (expected - account.getBalance()));
    }

    private static void testNegativeBalanceOnConcurrentDebit() throws InterruptedException {
        User user = new User(UUID.randomUUID(), "Bob", 30);
        TradingAccount account = new TradingAccount(user, 1000.0);

        int threadCount = 10;
        CountDownLatch startGate = new CountDownLatch(1);
        List<Thread> threads = new ArrayList<>();

        for (int i = 0; i < threadCount; i++) {
            Thread t = new Thread(() -> {
                try {
                    startGate.await();
                    account.debit(800.0);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            threads.add(t);
            t.start();
        }

        startGate.countDown();
        for (Thread t : threads) {
            t.join();
        }

        System.out.println("\n=== Check-Then-Act Test (Balance=1000, 10 threads debit 800) ===");
        System.out.println("Expected minimum balance: >= 0.0 (only 1 debit should succeed -> 200.0)");
        System.out.println("Actual balance:           " + account.getBalance());
    }
}
