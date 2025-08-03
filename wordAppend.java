public class wordAppend {
    public String wordAppend(String[] strings) {
        Map<String, Integer> map = new HashMap<>();
        StringBuilder result = new StringBuilder();

        for (String str : strings) {
            int count = map.getOrDefault(str, 0) + 1;
            map.put(str, count);

            if (count % 2 == 0) {
                result.append(str);
            }
        }

        return result.toString();
    }
}
