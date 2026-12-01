
import java.util.LinkedList;
import java.util.Queue;

public class FIFOEvictionPolicy<K> implements EvictionPolicy<K> {

    private Queue<K> queue = new LinkedList<>();

    @Override
    public K evict() {
        return queue.poll();
    }

    @Override 
    public void add(K key) {
        queue.offer(key);
    }

    @Override
    public void access(K key) {
        // No action needed for FIFO on access
    }

    @Override
    public void remove(K key) {
        queue.remove(key);
    }
    
}
