public interface EvictionPolicy<K>  {
    K evict();
    void access(K key);
    void add(K key);
    void remove(K key);
}
