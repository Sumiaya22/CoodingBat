public class zipZap {
    public String zipZap(String str) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < str.length()) {
            if (i + 2 < str.length()
                    && str.charAt(i) == 'z'
                    && str.charAt(i + 2) == 'p') {
                result.append('z');
                result.append('p');
                i += 3;
            } else {
                result.append(str.charAt(i));
                i++;
            }
        }
        return result.toString();
    }
}
