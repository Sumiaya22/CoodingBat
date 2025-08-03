public class fix34 {
    public int[] fix34(int[] nums) {
        int n = nums.length;
        int fourIndex = 0;

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == 3 && nums[i + 1] != 4) {
                while (fourIndex < n) {
                    if (nums[fourIndex] == 4 && (fourIndex == 0 || nums[fourIndex - 1] != 3)) {
                        break;
                    }
                    fourIndex++;
                }
                int temp = nums[i + 1];
                nums[i + 1] = nums[fourIndex];
                nums[fourIndex] = temp;
            }
        }

        return nums;
    }
}
