public class oneTwo {
    public String oneTwo(String str) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i + 2 < str.length()) {
            // take chars at i+1, i+2, then i
            result.append(str.charAt(i + 1));
            result.append(str.charAt(i + 2));
            result.append(str.charAt(i));
            i += 3;
        }
        return result.toString();
    }
}
