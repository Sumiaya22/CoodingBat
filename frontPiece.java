public class frontPiece {
    public int[] frontPiece(int[] nums) {
        int length = Math.min(nums.length, 2);
        int[] result = new int[length];
        for (int i = 0; i < length; i++) {
            result[i] = nums[i];
        }
        return result;
    }
}
