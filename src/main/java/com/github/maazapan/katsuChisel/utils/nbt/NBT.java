package com.github.maazapan.katsuChisel.utils.nbt;

import com.github.maazapan.katsuChisel.KatsuChisel;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;

public class NBT {

    private final ItemStack itemStack;

    public NBT(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public void setTag(String key, String value) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return;

        ItemMeta meta = itemStack.getItemMeta();
        meta.getPersistentDataContainer().set(new NamespacedKey(KatsuChisel.getInstance(), key), PersistentDataType.STRING, value);
        itemStack.setItemMeta(meta);
    }

    public boolean hasTag(String key) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return false;

        ItemMeta meta = itemStack.getItemMeta();
        return meta != null && meta.getPersistentDataContainer().has(new NamespacedKey(KatsuChisel.getInstance(), key), PersistentDataType.STRING);
    }

    public String getTag(String key) {
        if (itemStack == null || itemStack.getType() == Material.AIR) return null;

        ItemMeta meta = itemStack.getItemMeta();
        return meta.getPersistentDataContainer().get(new NamespacedKey(KatsuChisel.getInstance(), key), PersistentDataType.STRING);
    }
}
