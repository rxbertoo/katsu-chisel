package com.github.maazapan.katsuChisel.chisel.loader;

import com.github.maazapan.katsuChisel.KatsuChisel;
import com.github.maazapan.katsuChisel.chisel.ChiseledBlocks;
import com.github.maazapan.katsuChisel.chisel.block.ChiselBlock;
import com.github.maazapan.katsuChisel.chisel.block.imp.ChiselItemsAdder;
import com.github.maazapan.katsuChisel.chisel.block.imp.ChiselMaterial;
import com.github.maazapan.katsuChisel.chisel.block.imp.ChiselOraxen;
import com.github.maazapan.katsuChisel.chisel.manager.ChiselManager;
import com.github.maazapan.katsuChisel.utils.file.manager.FileManager;
import com.github.maazapan.katsuChisel.utils.file.type.FileType;
import dev.lone.itemsadder.api.CustomBlock;
import io.th0rgal.oraxen.api.OraxenBlocks;
import org.bukkit.Material;
import org.bukkit.plugin.PluginManager;

import java.util.logging.Logger;

public class ChiselLoader {

    private final FileManager fileManager;

    private final KatsuChisel plugin;
    private final Logger logger;

    public ChiselLoader(KatsuChisel plugin) {
        this.fileManager = new FileManager(plugin);
        this.logger = plugin.getLogger();
        this.plugin = plugin;
    }

    /**
     * Loads the chisel configurations and blocks.
     * from blocks.yml config file.
     */
    public void load() {
        ChiselManager chiselManager = plugin.getChiselManager();
        chiselManager.getChisels().clear();

        PluginManager pluginManager = plugin.getServer().getPluginManager();

        logger.info("Loading KatsuChisel blocks config...");

        for (String key : fileManager.getSection("chisel-blocks", FileType.BLOCKS).getKeys(false)) {
            ChiseledBlocks chiseledBlocks = new ChiseledBlocks();

            for (String s : fileManager.getStringList("chisel-blocks." + key, FileType.BLOCKS)) {
                try {
                    String identifier = s.toUpperCase().split(" ")[0];
                    String id = s.split(" ")[1].trim();

                    ChiselBlock chiselBlock = null;

                    switch (identifier) {

                        // [MATERIAL] is used to identify a block by its material.
                        case "[MATERIAL]": {
                            Material material = Material.valueOf(id);

                            if (!material.isBlock() || !material.isItem()) {
                                logger.warning("Material " + s + " is not block.");
                                continue;
                            }
                            chiselBlock = new ChiselMaterial(material.name());
                        }
                        break;

                        // [ITEMS_ADDER] is used to identify the blocks to the plugin itemAdders.
                        case "[ITEMS_ADDER]": {

                            if (pluginManager.getPlugin("ItemsAdder") == null) {
                                logger.warning("You current using ItemsAdder blocks, but you dont have installed ItemsAdder plugin, please install it to use this feature.");
                                continue;
                            }
                            CustomBlock customBlock = CustomBlock.getInstance(id);

                            if (customBlock == null) {
                                logger.warning("Custom block " + s + " is not found.");
                                continue;
                            }
                            chiselBlock = new ChiselItemsAdder(id);
                        }
                        break;

                        // [ORAXEN] is used to identify the blocks to the plugin Oraxen.
                        case "[ORAXEN]": {

                            if (pluginManager.getPlugin("Oraxen") == null) {
                                logger.warning("You current using Oraxen blocks, but you dont have installed Oraxen plugin, please install it to use this feature.");
                                continue;
                            }

                            if (!OraxenBlocks.isOraxenNoteBlock(id)) {
                                logger.warning("Oraxen note block " + s + " is not found.");
                                continue;
                            }

                            chiselBlock = new ChiselOraxen(id);
                        }
                        break;

                        default: {
                            logger.warning("Unknown block identifier: " + identifier + " in " + s);
                        }
                        break;
                    }

                    chiseledBlocks.getBlocks().add(chiselBlock);

                } catch (Exception e) {
                    logger.warning("Failed to load, block not found " + s);
                }
            }

            // Add the chisel block to the manager and save on the memory.
            chiselManager.addChisel(key, chiseledBlocks);
        }
        logger.info("KatsuChisel blocks config loaded successfully.");
    }
}
