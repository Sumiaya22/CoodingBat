public class count7 {
    public int count7(int n) {
        if (n == 0) {
            return 0;
        }
        int countForLastDigit = (n % 10 == 7) ? 1 : 0;
        return countForLastDigit + count7(n / 10);
    }
}
