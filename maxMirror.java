public class maxMirror {
    public int maxMirror(int[] nums) {
        if (nums.length == 0) return 0;

        int maxLen = 1;
        int n = nums.length;

        for (int start = 0; start < n; start++) {
            for (int end = start; end < n; end++) {
                int length = end - start + 1;
                if (isMirror(nums, start, end)) {
                    maxLen = Math.max(maxLen, length);
                }
            }
        }

        return maxLen;
    }

    private boolean isMirror(int[] nums, int start, int end) {
        int length = end - start + 1;

        for (int i = 0; i <= nums.length - length; i++) {
            boolean match = true;
            for (int j = 0; j < length; j++) {
                if (nums[start + j] != nums[i + length - 1 - j]) {
                    match = false;
                    break;
                }
            }
            if (match) return true;
        }

        return false;
    }
}
