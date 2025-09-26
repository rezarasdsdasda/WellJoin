package ru.welldev.module;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import ru.welldev.module.data.PlayerDataManager;
import ru.welldev.storage.Config;
import ru.welldev.storage.IConfig;
import ru.welldev.storage.item.ItemConfig;

public class JoinManager {
    private Config configManager;
    private PlayerDataManager playerDataManager;

    public JoinManager(Config configManager, PlayerDataManager playerDataManager) {
        this.configManager = configManager;
        this.playerDataManager = playerDataManager;
    }

    public void handlePlayerJoin(Player player) {
        IConfig config = configManager.getJoinConfig();

        if (!config.isEnabled()) return;

        boolean isFirstJoin = playerDataManager.isFirstJoin(player);

        if (config.getMessage() != null && !config.getMessage().isEmpty()) {
            String message = ChatColor.translateAlternateColorCodes('&',
                    config.getMessage().replace("%player%", player.getName()));
            player.sendMessage(message);
        }

        if (config.isTitleEnabled()) {
            String title = ChatColor.translateAlternateColorCodes('&',
                    config.getTitle().replace("%player%", player.getName()));
            String subtitle = ChatColor.translateAlternateColorCodes('&',
                    config.getSubtitle().replace("%player%", player.getName()));

            player.sendTitle(title, subtitle, 10, 70, 20);
        }

        if (config.isActionBarEnabled()) {
            String actionBarMsg = ChatColor.translateAlternateColorCodes('&',
                    config.getActionBarMessage().replace("%player%", player.getName()));

            sendActionBar(player, actionBarMsg);
        }

        ItemConfig itemConfig = config.getItemConfig();
        if (itemConfig.shouldGiveItem(isFirstJoin)) {
            giveJoinItem(player, itemConfig);
            playerDataManager.markPlayerReceivedItem(player);
        }
    }

    private void sendActionBar(Player player, String message) {
        try {
            player.sendMessage(ChatColor.translateAlternateColorCodes('&', message));
        } catch (Exception e) {
            player.sendMessage(message);
        }
    }

    private void giveJoinItem(Player player, ItemConfig itemConfig) {
        try {
            Material material = Material.matchMaterial(itemConfig.getMaterial());
            if (material != null && material.isItem()) {
                ItemStack item = new ItemStack(material, itemConfig.getAmount());

                if (itemConfig.getName() != null && !itemConfig.getName().isEmpty()) {
                    ItemMeta meta = item.getItemMeta();
                    if (meta != null) {
                        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', itemConfig.getName()));
                        item.setItemMeta(meta);
                    }
                }

                player.getInventory().addItem(item);
            }
        } catch (Exception e) {
        }
    }
}