package com.github.maazapan.katsuChisel.utils.gui.listener;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.utils.gui.InventoryCustom;
import org.bukkit.Material;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public class InventoryListener implements Listener {

    private KatsuChisel plugin;

    public InventoryListener(KatsuChisel plugin) {
        this.plugin = plugin;
    }

    /**
     * This method is called when a player clicks on a GUI item.
     * It checks if the clicked item is part of a GUI and handles the click event accordingly.
     *
     * @param event InventoryClickEvent
     */
    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        InventoryHolder holder = event.getInventory().getHolder();
        ItemStack itemStack = event.getCurrentItem();

        if (itemStack != null && itemStack.getType() != Material.AIR) {
            if (holder instanceof InventoryCustom) {
                InventoryCustom inventory = (InventoryCustom) holder;
                inventory.handleClick(event);

                event.setCancelled(true);
            }
        }
    }
}
