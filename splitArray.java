public class splitArray {
    public boolean splitArray(int[] nums) {
        return splitHelper(nums, 0, 0, 0);
    }

    private boolean splitHelper(int[] nums, int index, int group1, int group2) {
        if (index == nums.length) {
            return group1 == group2;
        }
        if (splitHelper(nums, index + 1, group1 + nums[index], group2)) {
            return true;
        }
        if (splitHelper(nums, index + 1, group1, group2 + nums[index])) {
            return true;
        }

        return false;
    }
}
