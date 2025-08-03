public class strCopies {
    public boolean strCopies(String str, String sub, int n) {
        int subLen = sub.length();
        if (n == 0) {
            return true;
        }
        if (str.length() < subLen) {
            return false;
        }
        if (str.substring(0, subLen).equals(sub)) {
            return strCopies(str.substring(1), sub, n - 1);
        } else {
            return strCopies(str.substring(1), sub, n);
        }
    }
}
