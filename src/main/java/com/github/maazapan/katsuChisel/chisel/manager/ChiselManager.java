package com.github.maazapan.katsuChisel.chisel.manager;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.chisel.ChiseledBlocks;
import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;
import com.github.maazapan.katsuChisel.utils.item.ItemBuilder;
import dev.lone.itemsadder.api.CustomBlock;
import io.th0rgal.oraxen.api.OraxenBlocks;
import org.bukkit.Sound;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;
import org.bukkit.plugin.PluginManager;

import java.util.HashMap;
import java.util.List;

public class ChiselManager {

    private final HashMap<String, ChiseledBlocks> chisels;
    private final KatsuChisel plugin;

    public ChiselManager(KatsuChisel plugin) {
        this.chisels = new HashMap<>();
        this.plugin = plugin;
    }

    /**
     * Rotate the block to the next facing direction.
     *
     * @param block The block to rotate.
     */
    public void rotateBlock(Block block) {
        ChiselBlock chiselBlock = getChiselBlock(block);
        chiselBlock.rotateBlock(block);
    }

    /**
     * Change the block to a chiseled block.
     *
     * @param block The block to change.
     */
    public void changeNextBlock(Block block) {
        ChiseledBlocks chiseledBlocks = getChiseledBlocks(block);

        ChiselBlock chiselBlock = getChiselBlock(block, chiseledBlocks);
        chiselBlock.remove(block.getLocation());

        ChiselBlock nextBlock = chiseledBlocks.getNextBlock(chiselBlock);

        block.getWorld().playSound(block.getLocation(), Sound.BLOCK_GRINDSTONE_USE, 0.4f, 2.0f);
        nextBlock.place(block.getLocation(), nextBlock.getId());
    }

    /**
     * Change the block to a specific chiseled block by ID.
     *
     * @param block The block to change.
     * @param id    The ID of the chiseled block to change to.
     */
    public void changeBlockById(Block block, String id) {
        ChiselBlock chiselBlock = getChiselBlock(block);
        chiselBlock.remove(block.getLocation());

        ChiselBlock changeBlock = getChiselBlockById(id);

        block.getWorld().playSound(block.getLocation(), Sound.BLOCK_GRINDSTONE_USE, 0.4f, 2.0f);
        changeBlock.place(block.getLocation(), changeBlock.getId());
    }


    /**
     * Get the chisel item from the configuration.
     * This method returns an ItemStack that represents the chisel item.
     *
     * @return ItemStack representing the chisel item.
     */
    public ItemStack getChiselItem() {
        return new ItemBuilder()
                .fromConfig("config.chisel-item")
                .setNBT("katsu_chisel_item", "chisel")
                .build();
    }

    /**
     * Get the ChiselBlock for the given block and ChiseledBlocks.
     * This method retrieves a ChiselBlock based on the block type and the provided ChiseledBlocks.
     *
     * @param block          The block to get the ChiselBlock for.
     * @param chiseledBlocks The ChiseledBlocks to search in.
     * @return The ChiselBlock if found, null otherwise.
     */
    public ChiselBlock getChiselBlock(Block block, ChiseledBlocks chiseledBlocks) {
        String id = getIdFromBlock(block);

        return chiseledBlocks.getBlocks().stream()
                .filter(chiselBlock -> chiselBlock.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Get the ChiselBlock for the given block.
     * This method retrieves a ChiselBlock based on the block type.
     *
     * @param block The block to get the ChiselBlock for.
     * @return The ChiselBlock if found, null otherwise.
     */
    public ChiselBlock getChiselBlock(Block block) {
        String id = getIdFromBlock(block);

        return chisels.values().stream()
                .flatMap(chiseledBlocks -> chiseledBlocks.getBlocks().stream())
                .filter(chiselBlock -> chiselBlock.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Get the ChiseledBlocks for the given block.
     *
     * @param block The block to get the ChiseledBlocks for.
     * @return The ChiseledBlocks if found, null otherwise.
     */
    public ChiseledBlocks getChiseledBlocks(Block block) {
        String id = getIdFromBlock(block);

        return chisels.values().stream()
                .filter(chiseledBlocks -> chiseledBlocks.getBlocks().stream()
                        .anyMatch(chiselBlock -> chiselBlock.getId().equals(id)))
                .findFirst()
                .orElse(null);
    }


    /**
     * Check the block can be chiseled.
     *
     * @param block The block to check.
     * @return true if the block can be chiseled, false otherwise.
     */
    public boolean canChiseled(Block block) {
        String blockId = getIdFromBlock(block);
        return getChiselBlockIds().contains(blockId);
    }

    /**
     * Get the ID of the block.
     * This method retrieves the ID of the block, considering custom blocks from ItemAdder and Oraxen.
     *
     * @param block The block to get the ID from.
     * @return The ID of the block as a string.
     */
    private String getIdFromBlock(Block block) {
        PluginManager manager = plugin.getServer().getPluginManager();

        if (manager.getPlugin("ItemsAdder") != null) {
            CustomBlock customBlock = CustomBlock.byAlreadyPlaced(block);
            if (customBlock != null) return customBlock.getId();
        }

        if (manager.getPlugin("Oraxen") != null) {
            boolean oraxenBlock = OraxenBlocks.isOraxenBlock(block);
            if (oraxenBlock) return OraxenBlocks.getOraxenBlock(block.getLocation()).getItemID();
        }

        return block.getType().name();
    }

    /**
     * Get a list of all chisel block IDs.
     * This method returns a list of strings representing the IDs of all chisel blocks.
     *
     * @return List of chisel block IDs.
     */
    public List<String> getChiselBlockIds() {
        return chisels.values().stream()
                .flatMap(chiseledBlocks -> chiseledBlocks.getBlocks().stream())
                .map(ChiselBlock::getId)
                .toList();
    }

    /***
     * Get a chisel block by its ID.
     * @param id The ID of the chisel block.
     * @return ChiselBlock if found, otherwise null.
     */
    public ChiselBlock getChiselBlockById(String id) {
        return chisels.values().stream()
                .flatMap(chiseledBlocks -> chiseledBlocks.getBlocks().stream())
                .filter(chiselBlock -> chiselBlock.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    /**
     * Save the chisel block with the given key.
     * This method allows you to add a new chisel block
     *
     * @param key         The key to identify the chisel block.
     * @param chiselBlock The chisel block to be saved.
     */
    public void addChisel(String key, ChiseledBlocks chiselBlock) {
        chisels.put(key, chiselBlock);
    }

    public HashMap<String, ChiseledBlocks> getChisels() {
        return chisels;
    }
}
