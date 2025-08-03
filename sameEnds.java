public class sameEnds {
    public String sameEnds(String str) {
        int len = str.length();
        for (int subLen = len / 2; subLen > 0; subLen--) {
            String start = str.substring(0, subLen);
            String end = str.substring(len - subLen);
            if (start.equals(end)) {
                return start;
            }
        }
        return "";
    }
}
