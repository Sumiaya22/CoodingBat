public class countTriple {
    public int countTriple(String str) {
        int count = 0;
        int len = str.length();

        for (int i = 0; i < len - 2; i++) {
            char ch = str.charAt(i);
            if (ch == str.charAt(i + 1) && ch == str.charAt(i + 2)) {
                count++;
            }
        }

        return count;
    }
}
