package com.github.maazapan.katsuChisel.chisel.block;

import com.github.maazapan.katsuChisel.chisel.block.type.ChiselBlockType;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

public abstract class ChiselBlock {

    private final String id;
    private final ChiselBlockType type;

    public ChiselBlock(String id, ChiselBlockType type) {
        this.id = id;
        this.type = type;
    }

    public abstract void place(Location location, String id);

    public abstract void remove(Location location);

    public abstract void rotateBlock(Block block);

    public abstract ItemStack getBlockItem();

    public String getId() {
        return id;
    }

    public ChiselBlockType getType() {
        return type;
    }
}
