package com.github.maazapan.katsuChisel.chisel.block.imp;

import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;
import com.github.maazapan.katsuChisel.chisel.block.type.ChiselBlockType;
import com.github.maazapan.katsuChisel.utils.KatsuUtils;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.Particle;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.Directional;
import org.bukkit.inventory.ItemStack;

public class ChiselMaterial extends ChiselBlock {

    public ChiselMaterial(String id) {
        super(id, ChiselBlockType.MATERIAL);
    }

    @Override
    public void place(Location location, String id) {
        Block block = location.getBlock();
        BlockFace facing = null;

        if (block.getBlockData() instanceof Directional) {
            Directional directional = (Directional) block.getBlockData();
            facing = directional.getFacing();
        }

        location.getBlock().setType(Material.valueOf(id));

        if (facing != null && block.getBlockData() instanceof Directional) {
            Directional directional = (Directional) block.getBlockData();
            directional.setFacing(facing);
            block.setBlockData(directional);
        }
        this.animationBlock(block);
    }

    @Override
    public void remove(Location location) {
        // NOTE: Not necessary for material blocks, as they are not custom blocks.
    }

    @Override
    public void rotateBlock(Block block) {
        if (!(block.getBlockData() instanceof Directional)) return;
        Directional directional = (Directional) block.getBlockData();

        BlockFace current = directional.getFacing();
        BlockFace nextFace = KatsuUtils.getNextFacing(current);

        directional.setFacing(nextFace);
        block.setBlockData(directional);

        this.animationBlock(block);
    }

    @Override
    public ItemStack getBlockItem() {
        return new ItemStack(Material.valueOf(getId()));
    }

    /**
     * Play sound and particle effects when a block is changed or rotated.
     *
     * @param block The block that was changed or rotated.
     */
    private void animationBlock(Block block) {
        Location location = block.getLocation().add(0.5, 0.5, 0.5);

        block.getWorld().playSound(location, block.getBlockData().getSoundGroup().getPlaceSound(), 1.0f, 1.0f);

        if (KatsuUtils.getVersion() < 1.21) {
            block.getWorld().spawnParticle(Particle.valueOf("BLOCK_CRACK"), location, 15, 0.3, 0.3, 0.3, 0, block.getBlockData());

        }else{
            block.getWorld().spawnParticle(Particle.BLOCK, location, 15, 0.3, 0.3, 0.3, 0, block.getBlockData());
        }
    }
}
