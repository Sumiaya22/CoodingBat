public class makeChocolate {
    public int makeChocolate(int small, int big, int goal) {
        int bigBarsUsed = Math.min(goal / 5, big);
        int remaining = goal - bigBarsUsed * 5;
        if (remaining <= small) {
            return remaining;
        } else {
            return -1;
        }
    }
}
