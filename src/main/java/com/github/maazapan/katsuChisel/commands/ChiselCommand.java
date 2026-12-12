package com.github.maazapan.katsuChisel.commands;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.chisel.loader.ChiselLoader;
import com.github.maazapan.katsuChisel.chisel.manager.ChiselManager;
import com.github.maazapan.katsuChisel.utils.file.manager.FileManager;
import com.github.maazapan.katsuChisel.utils.file.type.FileType;
import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import java.util.Arrays;
import java.util.List;

public class ChiselCommand implements CommandExecutor, TabCompleter {

    private final KatsuChisel plugin;

    public ChiselCommand(KatsuChisel plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command c, String s, String[] args) {
        FileManager config = new FileManager(plugin);

        if (!(args.length > 0)) {
            sender.sendMessage(config.get("messages.no-args"));
            return true;
        }

        switch (args[0].toLowerCase()) {
            /*
             * Reload the plugin configuration and blocks.
             * Command: /kchisel reload
             */
            case "reload": {
                if (!sender.hasPermission("kchisel.command.reload")) {
                    sender.sendMessage(config.get("messages.no-permission"));
                    return true;
                }

                config.reload(FileType.CONFIG);
                config.reload(FileType.BLOCKS);

                ChiselLoader loader = new ChiselLoader(plugin);
                loader.load();

                sender.sendMessage(config.get("messages.reloaded"));
            }
            break;

            /*
             * Give a chisel to a player.
             * Command: /kchisel give <player>
             */
            case "give": {
                if (!sender.hasPermission("kchisel.command.reload")) {
                    sender.sendMessage(config.get("messages.no-permission"));
                    return true;
                }

                ChiselManager chiselManager = plugin.getChiselManager();
                ItemStack chiselItem = chiselManager.getChiselItem();

                if (args.length > 1) {
                    if (Bukkit.getPlayer(args[1]) == null) {
                        sender.sendMessage(config.get("messages.no-player"));
                        return true;
                    }

                    Player player = Bukkit.getPlayer(args[1]);
                    player.getInventory().addItem(chiselItem);

                } else {
                    if (!(sender instanceof Player)) {
                        sender.sendMessage("Please specify a player name /kchisel give <player>.");
                        return true;
                    }

                    Player player = (Player) sender;

                    player.getInventory().addItem(chiselItem);
                }
                sender.sendMessage(config.get("messages.give-item"));
            }
            break;

            default:
                sender.sendMessage(config.get("messages.no-args"));
                break;
        }
        return false;
    }


    @Override
    public List<String> onTabComplete(CommandSender sender, Command c, String s, String[] args) {
        if (!sender.isOp()) return null;

        if (args.length == 1) {
            return Arrays.asList("give", "reload");
        }
        return null;
    }
}
