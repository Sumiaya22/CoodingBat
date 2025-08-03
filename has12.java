public class has12 {
    public boolean has12(int[] nums) {
        boolean foundOne = false;
        for (int num : nums) {
            if (num == 1) {
                foundOne = true;
            }
            if (foundOne && num == 2) {
                return true;
            }
        }
        return false;
    }
}
