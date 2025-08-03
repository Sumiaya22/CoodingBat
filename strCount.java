public class strCount {
    public int strCount(String str, String sub) {
        int subLen = sub.length();
        if (str.length() < subLen) {
            return 0;
        }
        if (str.substring(0, subLen).equals(sub)) {
            return 1 + strCount(str.substring(subLen), sub);
        } else {
            return strCount(str.substring(1), sub);
        }
    }
}
