public class squareUp {
    public int[] squareUp(int n) {
        int[] result = new int[n * n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                int index = i * n + j;
                if (j >= n - 1 - i) {
                    result[index] = n - j;
                } else {
                    result[index] = 0;
                }
            }
        }

        return result;
    }
}
