package ru.welldev.module.database;

import ru.welldev.WellJoin;
import ru.welldev.module.database.types.MySQLDatabase;
import ru.welldev.module.database.types.SQLiteDatabase;
import ru.welldev.storage.Config;
import ru.welldev.storage.database.DatabaseConfig;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.UUID;
import java.util.logging.Level;

public class DatabaseManager {
    private Config configManager;
    private DatabaseConfig dbConfig;
    private IDatabase database;

    public DatabaseManager(Config configManager) {
        this.configManager = configManager;
        this.dbConfig = new DatabaseConfig();
    }

    public boolean initializeDatabase() {
        loadDatabaseConfig();

        switch (dbConfig.getType()) {
            case MYSQL:
                database = new MySQLDatabase(dbConfig);
                break;
            case SQLITE:
            default:
                database = new SQLiteDatabase(dbConfig);
                break;
        }

        if (!database.connect()) {
            return false;
        }

        if (!database.initializeTables()) {
            return false;
        }
        return true;
    }

    private void loadDatabaseConfig() {
    }

    public Connection getConnection() throws SQLException {
        return database != null ? database.getConnection() : null;
    }

    public boolean playerExists(UUID playerId) {
        return database != null && database.playerExists(playerId);
    }

    public void createPlayer(UUID playerId, String playerName) {
        if (database != null) {
            database.createPlayer(playerId, playerName);
        }
    }

    public boolean hasPlayerReceivedItem(UUID playerId) {
        return database != null && database.hasPlayerReceivedItem(playerId);
    }

    public void setPlayerReceivedItem(UUID playerId, boolean received) {
        if (database != null) {
            database.setPlayerReceivedItem(playerId, received);
        }
    }

    public void updatePlayerName(UUID playerId, String playerName) {
        if (database != null) {
            database.updatePlayerName(playerId, playerName);
        }
    }

    public int getTotalPlayers() {
        return database != null ? database.getTotalPlayers() : 0;
    }

    public void closeConnection() {
        if (database != null) {
            database.disconnect();
        }
    }

    public DatabaseConfig getDatabaseConfig() {
        return dbConfig;
    }
}