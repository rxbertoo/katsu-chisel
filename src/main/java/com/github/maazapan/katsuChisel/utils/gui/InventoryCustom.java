package com.github.maazapan.katsuChisel.utils.gui;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.utils.file.manager.FileManager;
import com.github.maazapan.katsuChisel.utils.item.ItemBuilder;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;

public abstract class InventoryCustom implements InventoryHolder {

    private final String path;
    private Inventory inventory;

    public InventoryCustom(String path) {
        this.path = path;
    }

    /**
     * Creates the gui inventory based on the configuration file.
     * This method reads the configuration file to set the size and title of the inventory,
     */
    public void create() {
        FileManager config = new FileManager(KatsuChisel.getInstance());

        try {
            this.inventory = Bukkit.createInventory(this, config.getInt(path + ".size"), config.get(path + ".title"));

            for (String key : config.getSection(path + ".items").getKeys(false)) {
                ItemStack itemStack = new ItemBuilder()
                        .fromConfig(path + ".items." + key)
                        .setNBT("katsu_chisel_gui_item", "true")
                        .build();

                if (config.contains(path + ".items." + key + ".slots")) {
                    for (Integer slot : config.getIntList(path + ".items." + key + ".slots")) {
                        inventory.setItem(slot, itemStack);
                    }
                    continue;
                }
                inventory.setItem(
                        config.getInt(path + ".items." + key + ".slot"),
                        itemStack
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public abstract void handleClick(InventoryClickEvent event);

    public abstract void init();

    public void open(Player player) {
        player.openInventory(inventory);
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
