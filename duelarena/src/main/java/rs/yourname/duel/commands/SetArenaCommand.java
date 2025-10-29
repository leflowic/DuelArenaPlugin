package rs.yourname.duel.commands;

import org.bukkit.Location;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.util.StringUtil;
import rs.yourname.duel.DuelPlugin;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SetArenaCommand implements CommandExecutor, TabCompleter {

    private final DuelPlugin plugin;

    public SetArenaCommand(DuelPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!(sender instanceof Player)) {
            sender.sendMessage("Ovu komandu moze izvrsiti samo igrac.");
            return true;
        }
        Player p = (Player) sender;

        if (!p.hasPermission("duel.admin")) {
            p.sendMessage("§cNemas dozvolu (duel.admin).");
            return true;
        }

        if (args.length != 2) {
            p.sendMessage("§eUpotreba: /" + label + " <ime> <A|B>");
            return true;
        }

        String arenaName = args[0];
        String point = args[1];
        if (!(point.equalsIgnoreCase("A") || point.equalsIgnoreCase("B"))) {
            p.sendMessage("§cDrugi argument mora biti A ili B.");
            return true;
        }

        Location loc = p.getLocation();
        plugin.getArenaManager().savePointToConfig(arenaName, point, loc);

        p.sendMessage("§aPostavljen spawn " + point.toUpperCase() + " za arenu §b" + arenaName + "§a.");
        if (point.equalsIgnoreCase("A")) {
            p.sendMessage("§7Napomena: postavi i B spawn: /" + label + " " + arenaName + " B");
        }
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (args.length == 2) {
            return StringUtil.copyPartialMatches(args[1], Arrays.asList("A", "B"), new ArrayList<>());
        }
        return Collections.emptyList();
    }
}
