package ru.welldev.module.database;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.UUID;

public interface IDatabase {
    boolean connect();
    void disconnect();
    Connection getConnection() throws SQLException;
    boolean initializeTables();
    boolean playerExists(UUID playerId);
    void createPlayer(UUID playerId, String playerName);
    boolean hasPlayerReceivedItem(UUID playerId);
    void setPlayerReceivedItem(UUID playerId, boolean received);
    void updatePlayerName(UUID playerId, String playerName);
    int getTotalPlayers();
    void cleanupOldPlayers(int days);
}