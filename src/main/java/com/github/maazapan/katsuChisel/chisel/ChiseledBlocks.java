package com.github.maazapan.katsuChisel.chisel;

import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;

import java.util.ArrayList;
import java.util.List;

public class ChiseledBlocks {

    private final List<ChiselBlock> blocks;

    public ChiseledBlocks() {
        this.blocks = new ArrayList<>();
    }

    public List<ChiselBlock> getBlocks() {
        return blocks;
    }

    /**
     * Get the previous chisel block in the list.
     *
     * @param chiselBlock The current chisel block.
     * @return ChiselBlock if found, otherwise the last block in the list.
     */
    public ChiselBlock getNextBlock(ChiselBlock chiselBlock) {
        int index = blocks.indexOf(chiselBlock);

        if (index == -1 || index == blocks.size() - 1) {
            return blocks.get(0);
        }
        return blocks.get(index + 1);
    }
}
