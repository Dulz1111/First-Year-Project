public abstract class MatchBase {
    protected final Team teamA;
    protected final Team teamB;

    public MatchBase(Team a, Team b) {
        this.teamA = a;
        this.teamB = b;
    }

    public abstract void startMatch(java.util.Scanner sc);
}
