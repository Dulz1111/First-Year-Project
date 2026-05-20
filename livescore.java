import java.util.Scanner;

public class livescore {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== LiveScore Interactive Match ===");

        // Teams
        System.out.print("Enter Team A name: ");
        String nameA = sc.nextLine();
        System.out.print("Enter Team B name: ");
        String nameB = sc.nextLine();

        Team teamA = new Team(nameA);
        Team teamB = new Team(nameB);

        // Number of players (ask each match)
        int playerCount;
        while (true) {
            System.out.print("Enter number of players per team (minimum 5): ");
            playerCount = sc.nextInt(); sc.nextLine();
            if (playerCount >= 5) break;
            System.out.println("Minimum 5 players required.");
        }

        System.out.println("\nEnter players for " + nameA);
        for (int i = 0; i < playerCount; i++) {
            System.out.printf("Player %d: ", i+1);
            teamA.addPlayer(new Player(sc.nextLine()));
        }

        System.out.println("\nEnter players for " + nameB);
        for (int i = 0; i < playerCount; i++) {
            System.out.printf("Player %d: ", i+1);
            teamB.addPlayer(new Player(sc.nextLine()));
        }

        // Create match and start
        Match match = new Match(teamA, teamB);
        match.startMatch(sc);

        System.out.println("\nFinal scorecards:");

        // Print team A players
        System.out.println("\n" + teamA.getName());
        for (int i = 0; i < teamA.size(); i++) {
            System.out.println((i+1) + ". " + teamA.getPlayer(i));
        }
        System.out.println("\n" + teamB.getName());
        for (int i = 0; i < teamB.size(); i++) {
            System.out.println((i+1) + ". " + teamB.getPlayer(i));
        }

        sc.close();
    }
}
