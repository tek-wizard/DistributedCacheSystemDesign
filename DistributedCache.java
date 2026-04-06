import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class DistributedCache {
    private final List<CacheNode> cacheNodes;
    private final DistributionStrategy router;
    private final Database backendDb;

    public DistributedCache(int nodeCount, int capacityPerNode, DistributionStrategy router, Database database) {
        this.router = router;
        this.backendDb = database;
        this.cacheNodes = IntStream.range(0, nodeCount)
                .mapToObj(i -> new CacheNode("node-id-" + i, capacityPerNode, new LRUEvictionPolicy()))
                .collect(Collectors.toList());
    }

    public String get(String key) {
        CacheNode targetNode = locateNode(key);
        String result = targetNode.get(key);

        if (result == null) {
            result = backendDb.get(key);
            if (result != null) targetNode.put(key, result);
        }
        return result;
    }

    public void put(String key, String value) {
        locateNode(key).put(key, value);
        backendDb.put(key, value);
    }

    public String getNodeIdForKey(String key) {
        return locateNode(key).getNodeId();
    }

    private CacheNode locateNode(String key) {
        int targetIndex = router.selectNode(key, cacheNodes.size());
        return cacheNodes.get(targetIndex);
    }
}