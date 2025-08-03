import org.jetbrains.annotations.NotNull;

public class noTriples {
    public boolean noTriples(int @NotNull [] nums) {
        for (int i=0; i < (nums.length-2); i++) {
            int first = nums[i];
            if (nums[i+1]==first && nums[i+2]==first) return false;
        }
        return true;
    }
}
