package com.github.maazapan.katsuChisel.listeners;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.utils.nbt.NBT;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.inventory.ItemStack;

public class ChiselListener implements Listener {

    private KatsuChisel plugin;

    public ChiselListener(KatsuChisel plugin) {
        this.plugin = plugin;
    }

    /**
     * Check if the player is breaking a block with a chisel item.
     * If so, cancel the event to prevent the block from being broken.
     *
     * @param event BlockBreakEvent
     */
    @EventHandler
    public void onBreakBlock(BlockBreakEvent event) {
        ItemStack itemStack = event.getPlayer().getInventory().getItemInMainHand();

        NBT nbt = new NBT(itemStack);

        if (nbt.hasTag("katsu_chisel_item")) {
            event.setCancelled(true);
        }
    }

    /**
     * Check if the player is placing a block with a chisel item.
     * If so, cancel the event to prevent the block from being placed.
     *
     * @param event BlockPlaceEvent
     */
    @EventHandler
    public void onPlaceBlock(BlockPlaceEvent event) {
        ItemStack itemStack = event.getItemInHand();

        NBT nbt = new NBT(itemStack);

        if (nbt.hasTag("katsu_chisel_item")) {
            event.setCancelled(true);
        }
    }
}
