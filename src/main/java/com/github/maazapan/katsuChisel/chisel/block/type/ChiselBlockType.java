package com.github.maazapan.katsuChisel.chisel.block.type;

public enum ChiselBlockType {

    MATERIAL("material"),
    ITEM_ADDER("item_adder"),
    ORAXEN("oraxen");

    private final String id;

    ChiselBlockType(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}
