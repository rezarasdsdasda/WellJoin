package ru.welldev;

import org.bukkit.plugin.java.JavaPlugin;
import ru.welldev.module.JoinManager;
import ru.welldev.module.data.PlayerDataManager;
import ru.welldev.module.database.DatabaseManager;
import ru.welldev.storage.Config;
import ru.welldev.types.PlayerJoinListener;
import ru.welldev.types.PlayerQuitListener;

public class WellJoin extends JavaPlugin {
    private static WellJoin instance;
    private Config configManager;
    private DatabaseManager databaseManager;
    private JoinManager joinManager;
    private PlayerDataManager playerDataManager;

    @Override
    public void onEnable() {
        instance = this;

        this.configManager = new Config();
        this.databaseManager = new DatabaseManager(configManager);
        this.playerDataManager = new PlayerDataManager(databaseManager);
        this.joinManager = new JoinManager(configManager, playerDataManager);

        configManager.loadConfig();

        if (!databaseManager.initializeDatabase()) {
            getServer().getPluginManager().disablePlugin(this);
            return;
        }

        playerDataManager.loadPlayerData();

        getServer().getPluginManager().registerEvents(new PlayerJoinListener(joinManager), this);
        getServer().getPluginManager().registerEvents(new PlayerQuitListener(playerDataManager), this);

    }

    @Override
    public void onDisable() {
        if (playerDataManager != null) {
            playerDataManager.savePlayerData();
        }
        if (databaseManager != null) {
            databaseManager.closeConnection();
        }
    }

    public static WellJoin getInstance() {
        return instance;
    }

    public DatabaseManager getDatabaseManager() {
        return databaseManager;
    }

    public Config getConfigManager() {
        return configManager;
    }
}