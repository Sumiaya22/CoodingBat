public class countClumps {
    public int countClumps(int[] nums) {
        int count = 0;
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int val = nums[i];
            int clumpLength = 1;
            i++;
            while (i < n && nums[i] == val) {
                clumpLength++;
                i++;
            }
            if (clumpLength >= 2) {
                count++;
            }
        }

        return count;
    }
}
