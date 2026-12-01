public class CacheApplication {
    public static void main(String[] args) {
        System.out.println("Welcome to cache system !");

        System.out.println("Creating a cache with capacity 3 and FIFO eviction policy.");
        Cache<Integer, String> cache = new Cache<>(3, new FIFOEvictionPolicy<>());

        cache.put(1, "One");
        cache.put(2, "Two");
        cache.put(3, "Three");

        System.out.println(cache.get(1)); // Should print null, as 1 was evicted
        System.out.println(cache.get(2)); // Should print "Two"

        cache.put(5, "Five");

        System.out.println(cache.get(3)); // Should print null, as 3 was evicted
        System.out.println(cache.get(4)); // Should print "Four"
        System.out.println(cache.get(5)); 
        System.out.println(cache.get(2)); // Should print "Two"
        System.out.println(cache.get(1)); // Should print null, as 1 was evicted
    }
}