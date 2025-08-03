public class scoresSpecial {
    public int scoresSpecial(int[] a, int[] b) {
        return maxSpecialScore(a) + maxSpecialScore(b);
    }

    private int maxSpecialScore(int[] scores) {
        int max = 0;
        for (int score : scores) {
            if (score % 10 == 0 && score > max) {
                max = score;
            }
        }
        return max;
    }
}
