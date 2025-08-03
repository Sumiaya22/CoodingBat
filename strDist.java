public class strDist {
    public int strDist(String str, String sub) {
        int strLen = str.length();
        int subLen = sub.length();
        if (strLen < subLen) {
            return 0;
        }
        if (str.startsWith(sub) && str.endsWith(sub)) {
            return strLen;
        }
        if (!str.startsWith(sub)) {
            return strDist(str.substring(1), sub);
        }
        return strDist(str.substring(0, strLen - 1), sub);
    }
}
