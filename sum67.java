public class sum67 {
    public int sum67(int[] nums) {
        int sum = 0;
        boolean inSection = false;

        for (int num : nums) {
            if (num == 6) {
                inSection = true;
            } else if (inSection) {
                if (num == 7) {
                    inSection = false;
                }
            } else {
                sum += num;
            }
        }

        return sum;
    }
}
