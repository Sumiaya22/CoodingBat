public class mergeTwo {
    public String[] mergeTwo(String[] a, String[] b, int n) {
        String[] result = new String[n];
        int indexA = 0;
        int indexB = 0;
        int indexRes = 0;

        while (indexRes < n) {
            int compare = a[indexA].compareTo(b[indexB]);

            if (compare < 0) {
                result[indexRes++] = a[indexA++];
            } else if (compare > 0) {
                result[indexRes++] = b[indexB++];
            } else {
                result[indexRes++] = a[indexA];
                indexA++;
                indexB++;
            }
        }

        return result;
    }
}
