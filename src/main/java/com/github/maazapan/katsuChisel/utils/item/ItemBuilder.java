package com.github.maazapan.katsuChisel.utils.item;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.utils.KatsuUtils;
import com.github.maazapan.katsuChisel.utils.file.manager.FileManager;
import com.github.maazapan.katsuChisel.utils.nbt.NBT;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.Property;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.profile.PlayerProfile;

import java.lang.reflect.Field;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ItemBuilder {

    private ItemStack itemStack;

    public ItemBuilder(Material material) {
        this.itemStack = new ItemStack(material);
    }

    public ItemBuilder(ItemStack itemStack) {
        this.itemStack = itemStack;
    }

    public ItemBuilder() {

    }

    public ItemBuilder setName(String name) {
        ItemMeta meta = itemStack.getItemMeta();
        meta.setDisplayName(KatsuUtils.hex(name));
        itemStack.setItemMeta(meta);
        return this;
    }

    public ItemBuilder setLore(List<String> list) {
        ItemMeta im = itemStack.getItemMeta();
        List<String> lore = new ArrayList<>();

        for (String s : list) {
            lore.add(KatsuUtils.hex(s));
        }

        im.setLore(lore);
        itemStack.setItemMeta(im);
        return this;
    }

    public ItemBuilder setCustomModelData(int modelData) {
        ItemMeta meta = itemStack.getItemMeta();
        meta.setCustomModelData(modelData);
        itemStack.setItemMeta(meta);
        return this;
    }

    public ItemBuilder setNBT(String key, String value) {
        NBT nbt = new NBT(itemStack);
        nbt.setTag(key, value);
        return this;
    }

    public ItemBuilder setSkullBase64(String base64) {
        String[] versions = {"1.16", "1.17", "1.18"};

        for (String version : versions) {
            if (Bukkit.getVersion().contains(version)) {
                ItemStack head = new ItemStack(Material.PLAYER_HEAD, 1, (short) 3);
                SkullMeta meta = (SkullMeta) head.getItemMeta();
                GameProfile profile = new GameProfile(UUID.randomUUID(), "");

                profile.getProperties().put("textures", new Property("textures", base64));
                Field profileField = null;

                try {
                    profileField = meta.getClass().getDeclaredField("profile");
                    profileField.setAccessible(true);
                    profileField.set(meta, profile);

                } catch (IllegalArgumentException | IllegalAccessException | NoSuchFieldException |
                         SecurityException e) {
                    e.printStackTrace();
                }
                itemStack.setItemMeta(meta);
                return this;
            }
        }

        itemStack = new ItemStack(Material.PLAYER_HEAD);
        PlayerProfile profile = Bukkit.getServer().createPlayerProfile(UUID.randomUUID(), "RecyclerHead");

        try {
            profile.getTextures().setSkin(new URL(KatsuUtils.getURLFromBase64(base64)));
            SkullMeta meta = (SkullMeta) itemStack.getItemMeta();
            meta.setOwnerProfile(profile);
            itemStack.setItemMeta(meta);

        } catch (MalformedURLException e) {
            e.printStackTrace();
        }
        return this;
    }

    public ItemBuilder fromConfig(String path) {
        FileManager config = new FileManager(KatsuChisel.getInstance());

        if (itemStack == null) {
            this.itemStack = new ItemStack(Material.valueOf(config.get(path + ".id")));
        }

        if (config.contains(path + ".texture")) {
            this.setSkullBase64(config.get(path + ".texture"));
        }

        if (config.contains(path + ".display_name")) {
            this.setName(config.get(path + ".display_name"));
        }

        if (config.contains(path + ".lore")) {
            this.setLore(config.getStringList(path + ".lore"));
        }

        if (config.contains(path + ".model_data")) {
            this.setCustomModelData(config.getInt(path + ".model_data"));
        }

        if (config.contains(path + ".action")) {
            this.setNBT("katsu_chisel_action", config.get(path + ".action"));
        }
        return this;
    }

    public ItemStack build() {
        return itemStack;
    }
}
