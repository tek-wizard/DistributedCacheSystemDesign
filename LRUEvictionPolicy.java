import java.util.HashMap;
import java.util.Map;

public class LRUEvictionPolicy implements EvictionPolicy {
    private static class CacheEntry {
        String key;
        CacheEntry previous, next;
        CacheEntry(String key) { this.key = key; }
    }

    private final Map<String, CacheEntry> entryMap = new HashMap<>();
    private final CacheEntry startBoundary;
    private final CacheEntry endBoundary;

    public LRUEvictionPolicy() {
        startBoundary = new CacheEntry(null);
        endBoundary = new CacheEntry(null);
        startBoundary.next = endBoundary;
        endBoundary.previous = startBoundary;
    }

    @Override
    public void keyAccessed(String key) {
        if (entryMap.containsKey(key)) {
            detachNode(entryMap.get(key));
        }
        CacheEntry newEntry = new CacheEntry(key);
        entryMap.put(key, newEntry);
        insertAtFront(newEntry);
    }

    @Override
    public String getKeyToEvict() {
        return (endBoundary.previous == startBoundary) ? null : endBoundary.previous.key;
    }

    @Override
    public void removeKey(String key) {
        CacheEntry target = entryMap.remove(key);
        if (target != null) detachNode(target);
    }

    private void insertAtFront(CacheEntry entry) {
        entry.next = startBoundary.next;
        entry.previous = startBoundary;
        startBoundary.next.previous = entry;
        startBoundary.next = entry;
    }

    private void detachNode(CacheEntry entry) {
        entry.previous.next = entry.next;
        entry.next.previous = entry.previous;
    }
}