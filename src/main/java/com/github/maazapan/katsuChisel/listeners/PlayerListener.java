package com.github.maazapan.katsuChisel.listeners;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.chisel.gui.SelectInventory;
import com.github.maazapan.katsuChisel.chisel.manager.ChiselManager;
import com.github.maazapan.katsuChisel.integrations.IntegrationManager;
import com.github.maazapan.katsuChisel.utils.file.manager.FileManager;
import com.github.maazapan.katsuChisel.utils.nbt.NBT;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public class PlayerListener implements Listener {

    private final KatsuChisel plugin;

    public PlayerListener(KatsuChisel plugin) {
        this.plugin = plugin;
    }

    /**
     * Handles player interactions with blocks.
     * If the player is holding a chisel item, it allows them to change the block type
     * or open the chisel selection inventory.
     *
     * @param event The PlayerInteractEvent triggered by the player.
     */
    @EventHandler
    public void onPlayerInteract(PlayerInteractEvent event) {
        if (event.getHand() != EquipmentSlot.HAND || event.getClickedBlock() == null) return;

        ItemStack itemStack = event.getItem();
        NBT nbt = new NBT(itemStack);

        if (nbt.hasTag("katsu_chisel_item")) {
            IntegrationManager integrationManager = plugin.getIntegrationManager();
            ChiselManager chiselManager = plugin.getChiselManager();
            FileManager config = new FileManager(plugin);

            Block block = event.getClickedBlock();
            Player player = event.getPlayer();

            // Check if the player has permission to use the chisel.
            if (config.bool("config.permission-to-use.enable")) {
                if (!player.hasPermission(config.get("config.permission-to-use.permission"))) {
                    return;
                }
            }

            // Check if the block is chiselable.
            if (!chiselManager.canChiseled(block) || !integrationManager.canUse(player, block.getLocation())) return;

            // change the block type on left-click.
            if (event.getAction() == Action.LEFT_CLICK_BLOCK) {

                // If the player is sneaking, rotate the block instead of changing it.
                if (player.isSneaking()) {
                    chiselManager.rotateBlock(block);
                    return;
                }
                chiselManager.changeNextBlock(block);
                return;
            }

            // Open the chisel selection inventory on right-click.
            if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
                new SelectInventory(player, block, plugin).init();
            }
        }
    }
}
