public class Player {
    private final String name;
    private int runs;
    private int balls;
    private int wickets;
    private boolean out;

    public Player(String name) {
        this.name = name;
        this.runs = 0;
        this.balls = 0;
        this.wickets = 0;
        this.out = false;
    }

    public String getName() { return name; }
    public int getRuns() { return runs; }
    public int getBalls() { return balls; }
    public int getWickets() { return wickets; }
    public boolean isOut() { return out; }

    public void addRuns(int r) { this.runs += r; }
    public void addBall() { this.balls++; }
    public void addWicket() { this.wickets++; }
    public void setOut() { this.out = true; }

    @Override
    public String toString() {
        return name + (out ? " (out)" : "") + " R:" + runs + " B:" + balls + " W:" + wickets;
    }
}
