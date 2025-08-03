public class copies3 {
    public List<String> copies3(List<String> strings) {
        List<String> result = new ArrayList<>();
        for (String s : strings) {
            result.add(s + s + s);  // concatenate 3 times
        }
        return result;
    }
}
