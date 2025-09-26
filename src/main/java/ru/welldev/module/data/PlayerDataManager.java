package ru.welldev.module.data;

import org.bukkit.entity.Player;
import ru.welldev.module.database.DatabaseManager;

import java.util.UUID;

public class PlayerDataManager {
    private DatabaseManager databaseManager;

    public PlayerDataManager(DatabaseManager databaseManager) {
        this.databaseManager = databaseManager;
    }

    public void loadPlayerData() {
    }

    public void savePlayerData() {
    }

    public boolean hasPlayerReceivedItem(Player player) {
        return databaseManager.hasPlayerReceivedItem(player.getUniqueId());
    }

    public void markPlayerReceivedItem(Player player) {
        databaseManager.setPlayerReceivedItem(player.getUniqueId(), true);
    }

    public boolean isFirstJoin(Player player) {
        UUID playerId = player.getUniqueId();

        if (!databaseManager.playerExists(playerId)) {
            databaseManager.createPlayer(playerId, player.getName());
            return true;
        } else {
            databaseManager.updatePlayerName(playerId, player.getName());
            return false;
        }
    }

    public int getTotalPlayers() {
        return databaseManager.getTotalPlayers();
    }
}