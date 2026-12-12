package com.github.maazapan.katsuChisel.chisel.gui;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.chisel.ChiseledBlocks;
import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;
import com.github.maazapan.katsuChisel.chisel.manager.ChiselManager;
import com.github.maazapan.katsuChisel.utils.gui.InventoryCustom;
import com.github.maazapan.katsuChisel.utils.item.ItemBuilder;
import com.github.maazapan.katsuChisel.utils.nbt.NBT;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.inventory.ItemStack;

public class SelectInventory extends InventoryCustom {

    private final Player player;
    private final KatsuChisel plugin;
    private final Block block;

    public SelectInventory(Player player, Block block, KatsuChisel plugin) {
        super("config.inventory");
        this.player = player;
        this.plugin = plugin;
        this.block = block;
    }

    @Override
    public void handleClick(InventoryClickEvent event) {
        ItemStack itemStack = event.getCurrentItem();
        NBT nbt = new NBT(itemStack);

        // Change the block for the selected item.
        if (nbt.hasTag("katsu_chisel_block")) {
            ChiselManager chiselManager = plugin.getChiselManager();
            chiselManager.changeBlockById(block, nbt.getTag("katsu_chisel_block"));

            player.closeInventory();
            return;
        }

        // Execute the action based on the NBT tag.
        if (nbt.hasTag("katsu_chisel_action")) {
            String action = nbt.getTag("katsu_chisel_action");

            if (action.equalsIgnoreCase("CLOSE")) {
                player.playSound(player.getLocation(), Sound.BLOCK_LEVER_CLICK, 1, 2);
                player.closeInventory();
            }
        }
    }

    @Override
    public void init() {
        this.create();

        ChiselManager chiselManager = plugin.getChiselManager();
        ChiseledBlocks chiseledBlocks = chiselManager.getChiseledBlocks(block);

        // Set the items for the inventory.
        for (ChiselBlock chiselBlock : chiseledBlocks.getBlocks()) {
            ItemStack itemStack = new ItemBuilder(chiselBlock.getBlockItem())
                    .fromConfig("config.inventory.block-item")
                    .setNBT("katsu_chisel_block", chiselBlock.getId())
                    .build();

            getInventory().addItem(itemStack);
        }
        this.open(player);
    }
}
