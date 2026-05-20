import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Innings {
    private final Team battingTeam;
    private final Team bowlingTeam;
    private final List<BallEvent> events = new ArrayList<>();
    private int totalRuns = 0;
    private int wickets = 0;
    private final int oversLimit;
    private int legalBallsBowled = 0; // counts only legal deliveries

    public Innings(Team battingTeam, Team bowlingTeam, int oversLimit) {
        this.battingTeam = battingTeam;
        this.bowlingTeam = bowlingTeam;
        this.oversLimit = oversLimit;
    }

    public Team getBattingTeam() { return battingTeam; }
    public Team getBowlingTeam() { return bowlingTeam; }
    public int getTotalRuns() { return totalRuns; }
    public int getWickets() { return wickets; }
    public int getLegalBallsBowled() { return legalBallsBowled; }
    public int getOversLimit() { return oversLimit; }
    public List<BallEvent> getEvents() { return events; }

    public String scoreString() {
        int overs = legalBallsBowled / 6;
        int balls = legalBallsBowled % 6;
        return String.format("%d/%d (%d.%d overs)", totalRuns, wickets, overs, balls);
    }

    public boolean isComplete() {
        return (legalBallsBowled >= oversLimit * 6) || (wickets >= battingTeam.size() - 1); // all out when last wicket falls
    }

    /**
     * Play the innings interactively. Caller must provide initial striker, nonStriker indexes and initial bowler index.
     * Returns the last bowler index used (for convenience), though not strictly required.
     */
    public void playInnings(Scanner sc, int strikerIdx, int nonStrikerIdx, int bowlerIdx, int target) {
        Player striker = battingTeam.getPlayer(strikerIdx);
        Player nonStriker = battingTeam.getPlayer(nonStrikerIdx);
        Player bowler = bowlingTeam.getPlayer(bowlerIdx);

        int nextBatsmanPointer = 0;
        // find nextBatsmanPointer: first unused player index which is not striker or nonStriker
        for (int i = 0; i < battingTeam.size(); i++) {
            if (i == strikerIdx || i == nonStrikerIdx) continue;
            nextBatsmanPointer = i;
            break;
        }

        System.out.printf("Start Innings: %s batting vs %s bowling. Overs: %d\n", battingTeam.getName(), bowlingTeam.getName(), oversLimit);
        System.out.println("Opening batsmen: 1) " + striker.getName() + "  2) " + nonStriker.getName());
        System.out.println("Opening bowler: " + bowler.getName());

        while (!isComplete()) {
            int currentOver = (legalBallsBowled / 6) + 1;
            int currentBallInOver = (legalBallsBowled % 6) + 1;

            System.out.printf("\nOver %d Ball %d - Enter event (0 1 2 3 4 5 6 W WD NB): ", currentOver, currentBallInOver);
            String token = sc.next().trim().toUpperCase();

            int runsThisDelivery = 0;
            boolean wicketThis = false;
            boolean wideThis = false;
            boolean nbThis = false;

            switch (token) {
                case "0": runsThisDelivery = 0; break;
                case "1": runsThisDelivery = 1; break;
                case "2": runsThisDelivery = 2; break;
                case "3": runsThisDelivery = 3; break;
                case "4": runsThisDelivery = 4; break;
                case "5": runsThisDelivery = 5; break;
                case "6": runsThisDelivery = 6; break;
                case "W": wicketThis = true; break;
                case "WD": wideThis = true; runsThisDelivery = 1; break;
                case "NB": nbThis = true; runsThisDelivery = 1; break;
                default:
                    System.out.println("Invalid input. Use 0-6, W, WD, NB. Try again.");
                    continue;
            }

            // If wide or nb, don't count as legal ball; else increment legalBallsBowled
            if (!wideThis && !nbThis) {
                legalBallsBowled++;
            }

            // create event: note we pass currentOver and currentBallInOver as ball index for display purposes.
            BallEvent ev = new BallEvent(currentOver, currentBallInOver, runsThisDelivery, wicketThis, wideThis, nbThis,
                    wicketThis ? striker.getName() : striker.getName(), bowler.getName());
            events.add(ev);

            // tally runs
            totalRuns += runsThisDelivery;

            // update batsman/bowler stats
            if (!wideThis && !nbThis) {
                // legal delivery: ball faced by striker
                striker.addBall();
            }
            if (!wideThis && !nbThis && runsThisDelivery > 0) {
                striker.addRuns(runsThisDelivery);
            }
            // wides and nb: do not add runs to batsman in this simplified model (only extra run)
            // update bowler wicket count if wicket happened
            if (wicketThis) {
                wickets++;
                bowler.addWicket();
                striker.setOut();
                System.out.println("WICKET! " + striker.getName() + " is out.");

                // pick next batsman
                int nextIndex = -1;
                for (int i = 0; i < battingTeam.size(); i++) {
                    Player p = battingTeam.getPlayer(i);
                    if (!p.isOut() && !p.equals(striker) && !p.equals(nonStriker)) {
                        // ensure not already on field
                        boolean onField = false;
                        if (battingTeam.getPlayer(i) == striker || battingTeam.getPlayer(i) == nonStriker) onField = true;
                        if (!onField) { nextIndex = i; break; }
                    }
                }
                if (nextIndex == -1) {
                    // find by sequential pointer
                    nextIndex = nextBatsmanPointer;
                }

                if (nextIndex >= 0 && nextIndex < battingTeam.size()) {
                    Player nextBatsman = battingTeam.getPlayer(nextIndex);
                    System.out.println("Next batsman: " + nextBatsman.getName());
                    striker = nextBatsman;
                    // mark pointer forward for next time
                    // advance pointer until a player not out and not current nonStriker
                    nextBatsmanPointer++;
                    if (nextBatsmanPointer >= battingTeam.size()) nextBatsmanPointer = battingTeam.size() - 1;
                } else {
                    // no batsman left - all out
                    System.out.println("All out!");
                    break;
                }
            }

            // If runs is odd and it's a legal delivery, rotate strike
            if (!wideThis && !nbThis && runsThisDelivery % 2 == 1) {
                Player temp = striker;
                striker = nonStriker;
                nonStriker = temp;
            }

            // If legal ball ended an over, rotate strike and optionally change bowler (we keep same bowler until user selects new)
            if (!wideThis && !nbThis && (legalBallsBowled % 6 == 0)) {
                // rotate strike at over end
                Player temp = striker;
                striker = nonStriker;
                nonStriker = temp;
                System.out.println("End of over " + currentOver + ". Score: " + scoreString());
                // Optionally ask for next bowler
                System.out.println("Choose next bowler from " + bowlingTeam.getName() + " by number (or -1 to keep same):");
                for (int i = 0; i < bowlingTeam.size(); i++) {
                    System.out.printf("%d: %s\n", i+1, bowlingTeam.getPlayer(i).getName());
                }
                int pick = sc.nextInt();
                sc.nextLine();
                if (pick >= 1 && pick <= bowlingTeam.size()) {
                    bowler = bowlingTeam.getPlayer(pick - 1);
                } else {
                    System.out.println("Keeping same bowler: " + bowler.getName());
                }
            }

            // Print brief event
            System.out.println("Recorded: " + ev.describeEvent());
            System.out.println("Current: " + scoreString());

            // If target is provided (second innings), check whether target reached
            if (target > 0 && totalRuns >= target) {
                System.out.println("Target reached!");
                break;
            }
        } // end while

        System.out.println("\nInnings complete: " + battingTeam.getName() + " scored " + totalRuns + " / " + wickets + " in " + (legalBallsBowled/6) + "." + (legalBallsBowled%6) + " overs.");
    }
}
