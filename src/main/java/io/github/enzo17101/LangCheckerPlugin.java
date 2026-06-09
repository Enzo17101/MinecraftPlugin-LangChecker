package io.github.enzo17101;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.jetbrains.annotations.NotNull;

public class LangCheckerPlugin extends JavaPlugin implements CommandExecutor {

    @Override
    public void onEnable() {
        // Register the /lang command when the server starts
        if (getCommand("lang") != null) {
            getCommand("lang").setExecutor(this);
        }
        getLogger().info("LangChecker has been successfully enabled!");
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String[] args) {
        // Verify that /lang <player> is properly typed
        if (args.length != 1) {
            sender.sendMessage("§cCorrect usage: /lang <player>");
            return true;
        }

        // Search for the online player
        Player target = Bukkit.getPlayer(args[0]);

        if (target == null) {
            sender.sendMessage("§cThis player could not be found or is offline.");
            return true;
        }

        // Returns a String value such as "fr_fr" or "en_us".
        String locale = target.getLocale();

        // Display the result
        sender.sendMessage("§aThe language of player §e" + target.getName() + " §ais: §b" + locale);
        return true;
    }
}