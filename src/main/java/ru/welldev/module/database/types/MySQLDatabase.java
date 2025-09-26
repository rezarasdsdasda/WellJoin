package ru.welldev.module.database.types;

import ru.welldev.module.database.IDatabase;
import ru.welldev.storage.database.DatabaseConfig;

import java.sql.*;
import java.util.UUID;
import java.util.logging.Level;

public class MySQLDatabase implements IDatabase {
    private DatabaseConfig config;
    private Connection connection;

    public MySQLDatabase(DatabaseConfig config) {
        this.config = config;
    }

    @Override
    public boolean connect() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            String url = config.getConnectionString();
            connection = DriverManager.getConnection(url, config.getUsername(), config.getPassword());
            return true;
        } catch (ClassNotFoundException | SQLException e) {
            return false;
        }
    }

    @Override
    public void disconnect() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
        }
    }

    @Override
    public Connection getConnection() throws SQLException {
        return connection;
    }

    @Override
    public boolean initializeTables() {
        String sql = "CREATE TABLE IF NOT EXISTS joinmessage_players (" +
                "id INT PRIMARY KEY AUTO_INCREMENT," +
                "player_uuid VARCHAR(36) UNIQUE NOT NULL," +
                "player_name VARCHAR(16) NOT NULL," +
                "received_item BOOLEAN DEFAULT FALSE," +
                "first_join TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "last_join TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP," +
                "join_count INT DEFAULT 1," +
                "INDEX idx_uuid (player_uuid)," +
                "INDEX idx_name (player_name)" +
                ") ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;";

        try (Statement stmt = connection.createStatement()) {
            stmt.execute(sql);
            return true;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public boolean playerExists(UUID playerId) {
        String sql = "SELECT 1 FROM joinmessage_players WHERE player_uuid = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playerId.toString());
            ResultSet rs = stmt.executeQuery();
            return rs.next();
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void createPlayer(UUID playerId, String playerName) {

    }

    @Override
    public boolean hasPlayerReceivedItem(UUID playerId) {
        return false;
    }

    @Override
    public void setPlayerReceivedItem(UUID playerId, boolean received) {

    }

    @Override
    public void updatePlayerName(UUID playerId, String playerName) {

    }

    @Override
    public int getTotalPlayers() {
        return 0;
    }

    @Override
    public void cleanupOldPlayers(int days) {

    }
}