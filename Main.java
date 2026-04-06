public class Main {
    public static void main(String[] args) {
        Database myDb = new InMemoryDatabase();
        myDb.put("K1", "Value1");
        myDb.put("K2", "Value2");

        DistributedCache cluster = new DistributedCache(
                4, // Number of nodes
                3, // Capacity per node
                new ModuloDistributionStrategy(),
                myDb
        );

        cluster.put("K3", "Value3");

        System.out.println("Fetching K1: " + cluster.get("K1"));
        System.out.println("Fetching K2: " + cluster.get("K2"));
        System.out.println("Fetching K3: " + cluster.get("K3"));
        System.out.println("K1 is located on: " + cluster.getNodeIdForKey("K1"));
    }
}