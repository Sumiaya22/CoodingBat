public class countX {
    public int countX(String str) {
        if (str.isEmpty()) {
            return 0;
        }
        int countForFirstChar = (str.charAt(0) == 'x') ? 1 : 0;
        return countForFirstChar + countX(str.substring(1));
    }
}
