package com.github.maazapan.katsuChisel.utils.file.manager;

import com.github.maazapan.katsuChisel.utils.KatsuUtils;
import com.github.maazapan.katsuChisel.utils.file.type.FileType;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.util.List;

public class FileManager {

    private final Plugin plugin;

    public FileManager(Plugin plugin) {
        this.plugin = plugin;
    }

    private FileConfiguration getConfig(FileType type) {
        if (type == null) {
            type = FileType.CONFIG;
        }
        return YamlConfiguration.loadConfiguration(new File(plugin.getDataFolder() + "/" + type.getFileName()));
    }

    public String get(String path) {
        return KatsuUtils.hex(getConfig(null).getString(path));
    }

    public String get(String path, FileType type) {
        return KatsuUtils.hex(getConfig(type).getString(path));
    }

    public int getInt(String path) {
        return getConfig(null).getInt(path);
    }

    public int getInt(String path, FileType type) {
        return getConfig(type).getInt(path);
    }

    public List<String> getStringList(String path) {
        return getConfig(null).getStringList(path);
    }

    public List<String> getStringList(String path, FileType type) {
        return getConfig(type).getStringList(path);
    }


    public List<Integer> getIntList(String path) {
        return getConfig(null).getIntegerList(path);
    }

    public List<Integer> getIntList(String path, FileType type) {
        return getConfig(type).getIntegerList(path);
    }

    public ConfigurationSection getSection(String path) {
        return getConfig(null).getConfigurationSection(path);
    }

    public ConfigurationSection getSection(String path, FileType type) {
        return getConfig(type).getConfigurationSection(path);
    }

    public boolean contains(String path) {
        return getConfig(null).contains(path);
    }

    public boolean contains(String path, FileType type) {
        return getConfig(type).contains(path);
    }

    public boolean bool(String path) {
        return getConfig(null).getBoolean(path);
    }

    public void reload(FileType fileType){
        File file = new File(plugin.getDataFolder() + "/" + fileType.getFileName());
        YamlConfiguration.loadConfiguration(file);

        if (!file.exists()) {
            plugin.saveResource(fileType.getFileName(), false);
        }
    }
}
