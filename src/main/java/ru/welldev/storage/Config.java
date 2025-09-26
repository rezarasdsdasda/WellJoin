package ru.welldev.storage;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;
import ru.welldev.WellJoin;
import ru.welldev.module.enums.ItemGiveType;
import ru.welldev.storage.item.ItemConfig;
import ru.welldev.storage.join.JoinConfig;

import java.io.File;
import java.io.IOException;

public class Config {
    private File configFile;
    private FileConfiguration config;
    private JoinConfig joinConfig;

    public Config() {
        this.joinConfig = new JoinConfig();
    }

    public void loadConfig() {
        JavaPlugin plugin = WellJoin.getInstance();

        if (!plugin.getDataFolder().exists()) {
            plugin.getDataFolder().mkdirs();
        }

        configFile = new File(plugin.getDataFolder(), "config.yml");

        if (!configFile.exists()) {
            plugin.saveResource("config.yml", false);
        }

        config = YamlConfiguration.loadConfiguration(configFile);
        loadJoinConfig();
    }

    private void loadJoinConfig() {
        if (config.contains("join")) {
            joinConfig.setEnabled(config.getBoolean("join.enabled", true));
            joinConfig.setMessage(config.getString("join.message", "&6Привет!"));
            joinConfig.setTitleEnabled(config.getBoolean("join.title.enabled", false));
            joinConfig.setTitle(config.getString("join.title.text", "&aДобро пожаловать!"));
            joinConfig.setSubtitle(config.getString("join.title.subtitle", "&eНа сервер!"));
            joinConfig.setActionBarEnabled(config.getBoolean("join.actionbar.enabled", false));
            joinConfig.setActionBarMessage(config.getString("join.actionbar.message", "&bПриятной игры!"));
            joinConfig.setLogToConsole(config.getBoolean("join.log-to-console", false));

            // Загрузка конфигурации предмета
            loadItemConfig();
        }
    }

    private void loadItemConfig() {
        ItemConfig itemConfig = joinConfig.getItemConfig();

        if (config.contains("join.item")) {
            itemConfig.setEnabled(config.getBoolean("join.item.enabled", false));
            itemConfig.setGiveType(ItemGiveType.fromString(config.getString("join.item.give-type", "FIRST_JOIN")));
            itemConfig.setMaterial(config.getString("join.item.material", "STONE"));
            itemConfig.setAmount(config.getInt("join.item.amount", 1));
            itemConfig.setName(config.getString("join.item.name", "&6Приветственный предмет"));
        }
    }

    public IConfig getJoinConfig() {
        return joinConfig;
    }

    public void saveConfig() {
        try {
            config.save(configFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void reloadConfig() {
        loadConfig();
    }
}