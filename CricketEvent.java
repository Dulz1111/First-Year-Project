public abstract class CricketEvent {
    protected final int over;
    protected final int ball; // ball number within the over (1..6)

    public CricketEvent(int over, int ball) {
        this.over = over;
        this.ball = ball;
    }

    public int getOver() { return over; }
    public int getBall() { return ball; }

    public abstract String describeEvent();
}
