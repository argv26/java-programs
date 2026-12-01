import java.util.HashMap;
import java.util.Map;

public class Cache <K, V> {
    final int capacity;
    final Map<K, V> cache;
    final EvictionPolicy<K> evictionPolicy;

    Cache(int capacity, EvictionPolicy<K> evictionPolicy) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
        this.evictionPolicy = evictionPolicy;
    }

    public V get(K key) {
        if (!cache.containsKey(key)) {
            return null;
        }

        evictionPolicy.access(key);
        return cache.get(key);
    }

    public void put(K key, V value) {

        cache.put(key, value);
        evictionPolicy.add(key);

        if (cache.size() > capacity) {
            K evictedKey = evictionPolicy.evict();
            cache.remove(evictedKey);
        }

        
    }

    public void remove(K key) {
        cache.remove(key);
        evictionPolicy.remove(key);
    }
}