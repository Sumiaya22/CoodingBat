public class split53 {
    public boolean split53(int[] nums) {
        return helper(nums, 0, 0, 0);
    }

    private boolean helper(int[] nums, int index, int sum1, int sum2) {
        if (index == nums.length) {
            return sum1 == sum2;
        }

        int current = nums[index];

        if (current % 5 == 0) {
            return helper(nums, index + 1, sum1 + current, sum2);
        } else if (current % 3 == 0) {
            return helper(nums, index + 1, sum1, sum2 + current);
        } else {
            return helper(nums, index + 1, sum1 + current, sum2) ||
                    helper(nums, index + 1, sum1, sum2 + current);
        }
    }
}
