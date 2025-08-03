public class caughtSpeeding {
    public int caughtSpeeding(int speed, boolean isBirthday) {
        int speedLimit = isBirthday ? speed - 5 : speed;

        if (speedLimit <= 60) {
            return 0;
        } else if (speedLimit <= 80) {
            return 1;
        } else {
            return 2;
        }
    }
}
