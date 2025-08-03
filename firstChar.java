public class firstChar {
    public Map<String, String> firstChar(String[] strings) {
        Map<String, String> map = new HashMap<>();

        for (String str : strings) {
            String key = str.substring(0, 1);

            if (map.containsKey(key)) {
                map.put(key, map.get(key) + str);
            } else {
                map.put(key, str);
            }
        }

        return map;
    }
}
