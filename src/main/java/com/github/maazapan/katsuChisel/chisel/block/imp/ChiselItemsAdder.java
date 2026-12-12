package com.github.maazapan.katsuChisel.chisel.block.imp;

import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;
import com.github.maazapan.katsuChisel.chisel.block.type.ChiselBlockType;
import dev.lone.itemsadder.api.CustomBlock;
import org.bukkit.Location;
import org.bukkit.block.Block;
import org.bukkit.inventory.ItemStack;

public class ChiselItemsAdder extends ChiselBlock {

    public ChiselItemsAdder(String block) {
        super(block, ChiselBlockType.ITEM_ADDER);
    }


    @Override
    public void place(Location location, String id) {
        CustomBlock customBlock = CustomBlock.getInstance(id);

        customBlock.place(location);
        customBlock.playBreakEffect();
        customBlock.playPlaceSound();
    }

    @Override
    public void remove(Location location) {
        CustomBlock.remove(location);
    }

    @Override
    public void rotateBlock(Block block) {

    }

    @Override
    public ItemStack getBlockItem() {
        return CustomBlock.getInstance(getId()).getItemStack();
    }
}
