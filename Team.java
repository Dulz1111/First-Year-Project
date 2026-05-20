import java.util.ArrayList;
import java.util.List;

public class Team {
    private final String name;
    private final List<Player> players;

    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<>();
    }

    public String getName() { return name; }
    public List<Player> getPlayers() { return players; }

    public void addPlayer(Player p) { players.add(p); }

    public Player getPlayer(int index) {
        if (index < 0 || index >= players.size()) return null;
        return players.get(index);
    }

    public int size() { return players.size(); }

    @Override
    public String toString() {
        return name + " (" + players.size() + " players)";
    }
}
