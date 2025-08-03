import org.jetbrains.annotations.NotNull;

public class MapBully {
    public Map<String, String> mapShare(@NotNull Map<String, String> map) {
        if (map.containsKey("a")) {
            map.put("b", map.get("a"));
        }
        map.remove("c");
        return map;
    }
}



