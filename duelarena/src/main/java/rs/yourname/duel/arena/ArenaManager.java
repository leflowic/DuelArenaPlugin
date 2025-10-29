package rs.yourname.duel.arena;

import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import rs.yourname.duel.DuelPlugin;
import rs.yourname.duel.util.LocationUtil;

import java.util.*;

public class ArenaManager {

    private final DuelPlugin plugin;
    private final Map<String, Arena> arenas = new HashMap<>();

    public ArenaManager(DuelPlugin plugin) {
        this.plugin = plugin;
    }

    public void loadFromConfig() {
        arenas.clear();
        ConfigurationSection section = plugin.getConfig().getConfigurationSection("arenas");
        if (section == null) return;
        for (String name : section.getKeys(false)) {
            Arena arena = new Arena(name);
            ConfigurationSection aSec = section.getConfigurationSection(name + ".A");
            ConfigurationSection bSec = section.getConfigurationSection(name + ".B");
            if (aSec != null) arena.setSpawnA(LocationUtil.deserializeLocation(aSec));
            if (bSec != null) arena.setSpawnB(LocationUtil.deserializeLocation(bSec));
            arenas.put(name.toLowerCase(Locale.ROOT), arena);
        }
    }

    public Arena getOrCreate(String name) {
        return arenas.computeIfAbsent(name.toLowerCase(Locale.ROOT), Arena::new);
    }

    public void savePointToConfig(String name, String point, Location loc) {
        String base = "arenas." + name + "." + point.toUpperCase(Locale.ROOT);
        ConfigurationSection sec = plugin.getConfig().createSection(base);
        LocationUtil.serializeLocation(loc, sec);
        plugin.saveConfig();

        Arena arena = getOrCreate(name);
        if ("A".equalsIgnoreCase(point)) arena.setSpawnA(loc);
        else arena.setSpawnB(loc);
    }
}
