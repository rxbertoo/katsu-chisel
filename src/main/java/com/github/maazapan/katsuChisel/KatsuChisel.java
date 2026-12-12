package com.github.maazapan.katsuChisel;

import com.github.maazapan.katsuChisel.chisel.loader.ChiselLoader;
import com.github.maazapan.katsuChisel.chisel.manager.ChiselManager;
import com.github.maazapan.katsuChisel.commands.ChiselCommand;
import com.github.maazapan.katsuChisel.integrations.IntegrationManager;
import com.github.maazapan.katsuChisel.integrations.update.UpdateChecker;
import com.github.maazapan.katsuChisel.listeners.ChiselListener;
import com.github.maazapan.katsuChisel.listeners.PlayerListener;
import com.github.maazapan.katsuChisel.utils.file.creator.FileCreator;
import com.github.maazapan.katsuChisel.utils.gui.listener.InventoryListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class KatsuChisel extends JavaPlugin {

    private ChiselManager chiselManager;
    private IntegrationManager integrationManager;

    private static KatsuChisel instance;


    @Override
    public void onEnable() {
        // Plugin startup logic
        this.chiselManager = new ChiselManager(this);

        this.registerFiles();
        this.registerListeners();
        this.registerCommands();
        this.registerCheckForUpdates();

        // Load the chisel blocks from the configuration file
        ChiselLoader chiselLoader = new ChiselLoader(this);
        chiselLoader.load();

        this.integrationManager = new IntegrationManager();
        this.integrationManager.load();

        // Set the instance of the plugin
        instance = this;
    }

    private void registerCommands() {
        getCommand("kchisel").setExecutor(new ChiselCommand(this));
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new PlayerListener(this), this);
        getServer().getPluginManager().registerEvents(new ChiselListener(this), this);
        getServer().getPluginManager().registerEvents(new InventoryListener(this), this);
    }

    /**
     * Registers the necessary files for the plugin.
     * Creates config.yml and blocks.yml in the plugin's data folder.
     */
    private void registerFiles() {
        new FileCreator("config.yml", this).create();
        new FileCreator("blocks.yml", this).create();
    }

    private void registerCheckForUpdates() {
        new UpdateChecker(this, 127082).getVersion(version -> {

            if (!getDescription().getVersion().equals(version)) {
                getLogger().info("There is a new update available https://www.spigotmc.org/resources/127082");
                return;
            }
            getLogger().info("There is not a new update available.");
        });

    }

    public ChiselManager getChiselManager() {
        return chiselManager;
    }

    public IntegrationManager getIntegrationManager() {
        return integrationManager;
    }

    public static KatsuChisel getInstance() {
        return instance;
    }
}
