import org.jetbrains.annotations.NotNull;

public class arrayCount9 {
    public int arrayCount9(int @NotNull [] nums) {
        int count = 0;
        for (int i=0; i<nums.length; i++) {
            if (nums[i] == 9) {
                count++;
            }
        }
        return count;
    }
}
