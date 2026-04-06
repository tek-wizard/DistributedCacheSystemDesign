public class ModuloDistributionStrategy implements DistributionStrategy {
    @Override
    public int selectNode(String key, int totalNodes) {
        if (totalNodes <= 0) throw new IllegalArgumentException("Node count must be positive");
        // Math.abs handles negative hash codes to ensure a valid index
        return Math.abs(key.hashCode()) % totalNodes;
    }
}