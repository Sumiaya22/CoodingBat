public class withoutString {
    public String withoutString(String base, String remove) {
        StringBuilder result = new StringBuilder();
        String baseLower = base.toLowerCase();
        String removeLower = remove.toLowerCase();
        int i = 0;
        int removeLen = remove.length();

        while (i < base.length()) {
            if (i + removeLen <= base.length() && baseLower.substring(i, i + removeLen).equals(removeLower)) {
                i += removeLen;
            } else {
                result.append(base.charAt(i));
                i++;
            }
        }
        return result.toString();
    }
}
