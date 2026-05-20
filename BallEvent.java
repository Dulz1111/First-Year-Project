import java.util.Objects;

public class BallEvent extends CricketEvent {
    private final int runs;         // runs credited for this event (including extras)
    private final boolean wicket;
    private final boolean wide;
    private final boolean noBall;
    private final String batsman;   // name or "-" for extras/no batsman change
    private final String bowler;

    public BallEvent(int over, int ball, int runs, boolean wicket, boolean wide, boolean noBall, String batsman, String bowler) {
        super(over, ball);
        this.runs = runs;
        this.wicket = wicket;
        this.wide = wide;
        this.noBall = noBall;
        this.batsman = batsman;
        this.bowler = bowler;
    }

    public int getRuns() { return runs; }
    public boolean isWicket() { return wicket; }
    public boolean isWide() { return wide; }
    public boolean isNoBall() { return noBall; }
    public String getBatsman() { return batsman; }
    public String getBowler() { return bowler; }

    @Override
    public String describeEvent() {
        return toString();
    }

    @Override
    public String toString() {
        String type;
        if (wicket) type = "WICKET";
        else if (wide) type = "WD+" + runs;
        else if (noBall) type = "NB+" + runs;
        else type = (runs == 0) ? "0" : "+" + runs;
        return String.format("Over %d.%d %s by %s (batsman: %s)", over, ball, type, bowler, batsman);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof BallEvent)) return false;
        BallEvent that = (BallEvent) o;
        return over == that.over && ball == that.ball && runs == that.runs && wicket == that.wicket && wide == that.wide && noBall == that.noBall && Objects.equals(batsman, that.batsman) && Objects.equals(bowler, that.bowler);
    }

    @Override
    public int hashCode() {
        return Objects.hash(over, ball, runs, wicket, wide, noBall, batsman, bowler);
    }
}
