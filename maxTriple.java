public class maxTriple {
    public int maxTriple(int[] nums) {
        int mid = nums.length / 2;
        int first = nums[0];
        int middle = nums[mid];
        int last = nums[nums.length - 1];
        return Math.max(first, Math.max(middle, last));
    }
}
