import java.util.HashMap;
import java.util.Map;

public class CacheNode {
    private final String nodeId;
    private final int maxCapacity;
    private final Map<String, String> localStore = new HashMap<>();
    private final EvictionPolicy policy;

    public CacheNode(String nodeId, int capacity, EvictionPolicy policy) {
        this.nodeId = nodeId;
        this.maxCapacity = capacity;
        this.policy = policy;
    }

    public String get(String key) {
        if (!localStore.containsKey(key)) return null;
        policy.keyAccessed(key);
        return localStore.get(key);
    }

    public void put(String key, String value) {
        if (!localStore.containsKey(key) && localStore.size() >= maxCapacity) {
            String victim = policy.getKeyToEvict();
            if (victim != null) {
                localStore.remove(victim);
                policy.removeKey(victim);
            }
        }
        localStore.put(key, value);
        policy.keyAccessed(key);
    }

    public String getNodeId() { return nodeId; }
}