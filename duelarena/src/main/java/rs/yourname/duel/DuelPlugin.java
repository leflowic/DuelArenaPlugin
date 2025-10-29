package rs.yourname.duel;

import org.bukkit.plugin.java.JavaPlugin;
import rs.yourname.duel.arena.ArenaManager;
import rs.yourname.duel.commands.SetArenaCommand;

public class DuelPlugin extends JavaPlugin {

    private static DuelPlugin instance;
    private ArenaManager arenaManager;

    @Override
    public void onEnable() {
        instance = this;
        saveDefaultConfig(); // kreira config.yml ako ne postoji

        this.arenaManager = new ArenaManager(this);
        this.arenaManager.loadFromConfig();

        getCommand("setarena").setExecutor(new SetArenaCommand(this));
        getCommand("setarena").setTabCompleter(new SetArenaCommand(this));

        getLogger().info("DuelArena plugin ukljucen.");
    }

    @Override
    public void onDisable() {
        getLogger().info("DuelArena plugin iskljucen.");
    }

    public static DuelPlugin getInstance() {
        return instance;
    }

    public ArenaManager getArenaManager() {
        return arenaManager;
    }
}
