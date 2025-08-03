public class changeXY {
    public String changeXY(String str) {
        if (str.isEmpty()) {
            return "";
        }
        char firstChar = str.charAt(0);
        if (firstChar == 'x') {
            return 'y' + changeXY(str.substring(1));
        } else {
            return firstChar + changeXY(str.substring(1));
        }
    }
}
