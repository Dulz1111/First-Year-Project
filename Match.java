import java.util.Scanner;

public class Match extends MatchBase {
    private Innings firstInnings;
    private Innings secondInnings;
    private int overs;

    public Match(Team a, Team b) {
        super(a, b);
    }

    @Override
    public void startMatch(Scanner sc) {
        // Toss
        System.out.println("Who won the toss? 1) " + teamA.getName() + "  2) " + teamB.getName());
        int toss = sc.nextInt(); sc.nextLine();

        Team tossWinner = (toss == 1) ? teamA : teamB;
        Team tossLoser = (toss == 1) ? teamB : teamA;
        System.out.println(tossWinner.getName() + " won the toss.");

        // Who will bat first?
        System.out.println("Who will bat first? 1) " + teamA.getName() + "  2) " + teamB.getName());
        int batFirst = sc.nextInt(); sc.nextLine();

        Team battingFirst = (batFirst == 1) ? teamA : teamB;
        Team bowlingFirst = (batFirst == 1) ? teamB : teamA;

        // Overs
        System.out.print("Enter total overs for match (per innings): ");
        overs = sc.nextInt(); sc.nextLine();

        // Choose opening batsmen and bowler for first innings
        System.out.println("Select two opening batsmen from " + battingFirst.getName());
        for (int i = 0; i < battingFirst.size(); i++) {
            System.out.printf("%d) %s\n", i+1, battingFirst.getPlayer(i).getName());
        }
        System.out.print("Choose striker number: ");
        int strikerIdx = sc.nextInt(); sc.nextLine();
        System.out.print("Choose non-striker number: ");
        int nonStrikerIdx = sc.nextInt(); sc.nextLine();

        System.out.println("Select opening bowler from " + bowlingFirst.getName());
        for (int i = 0; i < bowlingFirst.size(); i++) {
            System.out.printf("%d) %s\n", i+1, bowlingFirst.getPlayer(i).getName());
        }
        System.out.print("Choose bowler number: ");
        int bowlerIdx = sc.nextInt(); sc.nextLine();

        // First Innings
        firstInnings = new Innings(battingFirst, bowlingFirst, overs);
        firstInnings.playInnings(sc, strikerIdx - 1, nonStrikerIdx - 1, bowlerIdx - 1, 0);

        int target = firstInnings.getTotalRuns() + 1;
        System.out.println("\nTarget for second innings: " + target);

        // Setup second innings (swap batting/bowling)
        Team battingSecond = bowlingFirst;
        Team bowlingSecond = battingFirst;

        // Select opening batsmen for second innings
        System.out.println("Select two opening batsmen for " + battingSecond.getName());
        for (int i = 0; i < battingSecond.size(); i++) {
            System.out.printf("%d) %s\n", i+1, battingSecond.getPlayer(i).getName());
        }
        System.out.print("Choose striker number: ");
        int s2 = sc.nextInt(); sc.nextLine();
        System.out.print("Choose non-striker number: ");
        int ns2 = sc.nextInt(); sc.nextLine();

        System.out.println("Select opening bowler for second innings from " + bowlingSecond.getName());
        for (int i = 0; i < bowlingSecond.size(); i++) {
            System.out.printf("%d) %s\n", i+1, bowlingSecond.getPlayer(i).getName());
        }
        System.out.print("Choose bowler number: ");
        int b2 = sc.nextInt(); sc.nextLine();

        secondInnings = new Innings(battingSecond, bowlingSecond, overs);
        secondInnings.playInnings(sc, s2 - 1, ns2 - 1, b2 - 1, target);

        // Determine result
        int r1 = firstInnings.getTotalRuns();
        int r2 = secondInnings.getTotalRuns();
        System.out.println("\nMatch Result:");
        if (r2 > r1) {
            System.out.println(battingSecond.getName() + " won by " + (battingSecond == teamA ? (r2 - r1) : (r2 - r1)) + " runs/ wickets (target chase).");
        } else if (r2 == r1) {
            System.out.println("Match tied.");
        } else {
            System.out.println(battingFirst.getName() + " won by " + (r1 - r2) + " runs.");
        }
    }
}
