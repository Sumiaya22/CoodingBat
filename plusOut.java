public class plusOut {
    public String plusOut(String str, String word) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        int wordLen = word.length();

        while (i < str.length()) {
            if (i <= str.length() - wordLen && str.substring(i, i + wordLen).equals(word)) {
                result.append(word);
                i += wordLen;
            } else {
                result.append('+');
                i++;
            }
        }

        return result.toString();
    }
}
