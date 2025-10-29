package rs.yourname.duel.arena;

import org.bukkit.Location;

public class Arena {
    private final String name;
    private Location spawnA;
    private Location spawnB;

    public Arena(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public Location getSpawnA() { return spawnA; }
    public Location getSpawnB() { return spawnB; }
    public void setSpawnA(Location spawnA) { this.spawnA = spawnA; }
    public void setSpawnB(Location spawnB) { this.spawnB = spawnB; }

    public boolean isComplete() {
        return spawnA != null && spawnB != null;
    }
}
