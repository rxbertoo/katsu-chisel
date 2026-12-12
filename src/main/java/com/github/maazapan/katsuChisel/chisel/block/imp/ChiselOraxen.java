package com.github.maazapan.katsuChisel.chisel.block.imp;

import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;
import com.github.maazapan.katsuChisel.chisel.block.type.ChiselBlockType;
import io.th0rgal.oraxen.api.OraxenBlocks;
import io.th0rgal.oraxen.api.OraxenItems;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

public class ChiselOraxen extends ChiselBlock {

    public ChiselOraxen(String block) {
        super(block, ChiselBlockType.ORAXEN);
    }

    @Override
    public void place(Location location, String id) {
        OraxenBlocks.place(id, location);
    }

    @Override
    public void remove(Location location) {
      //  OraxenBlocks.remove(location, null);
    }

    @Override
    public void rotateBlock(Block block) {

    }

    @Override
    public ItemStack getBlockItem() {
        return OraxenItems.getItemById(getId()).build();
    }
}
