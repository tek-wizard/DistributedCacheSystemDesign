import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDatabase implements Database {
    private final Map<String, String> persistentMap = new ConcurrentHashMap<>();

    @Override
    public String get(String key) { return persistentMap.get(key); }

    @Override
    public void put(String key, String value) { persistentMap.put(key, value); }
}