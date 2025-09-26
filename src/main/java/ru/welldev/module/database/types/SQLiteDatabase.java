package ru.welldev.module.database.types;

import ru.welldev.WellJoin;
import ru.welldev.module.database.IDatabase;
import ru.welldev.storage.database.DatabaseConfig;

import java.sql.*;
import java.util.UUID;
import java.util.logging.Level;

public class SQLiteDatabase implements IDatabase {
    private DatabaseConfig config;
    private Connection connection;

    public SQLiteDatabase(DatabaseConfig config) {
        this.config = config;
    }

    @Override
    public boolean connect() {
        try {
            Class.forName("org.sqlite.JDBC");
            String url = config.getConnectionString();
            connection = DriverManager.getConnection(url);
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
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "player_uuid VARCHAR(36) UNIQUE NOT NULL," +
                "player_name VARCHAR(16) NOT NULL," +
                "received_item BOOLEAN DEFAULT FALSE," +
                "first_join TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "last_join TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                "join_count INTEGER DEFAULT 1" +
                ");";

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
        String sql = "INSERT OR IGNORE INTO joinmessage_players (player_uuid, player_name) VALUES (?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playerId.toString());
            stmt.setString(2, playerName);
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public boolean hasPlayerReceivedItem(UUID playerId) {
        String sql = "SELECT received_item FROM joinmessage_players WHERE player_uuid = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playerId.toString());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getBoolean("received_item");
            }
            return false;
        } catch (SQLException e) {
            return false;
        }
    }

    @Override
    public void setPlayerReceivedItem(UUID playerId, boolean received) {
        String sql = "UPDATE joinmessage_players SET received_item = ? WHERE player_uuid = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setBoolean(1, received);
            stmt.setString(2, playerId.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public void updatePlayerName(UUID playerId, String playerName) {
        String sql = "UPDATE joinmessage_players SET player_name = ?, last_join = CURRENT_TIMESTAMP, join_count = join_count + 1 WHERE player_uuid = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, playerName);
            stmt.setString(2, playerId.toString());
            stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }

    @Override
    public int getTotalPlayers() {
        String sql = "SELECT COUNT(*) as total FROM joinmessage_players";

        try (Statement stmt = connection.createStatement()) {
            ResultSet rs = stmt.executeQuery(sql);
            if (rs.next()) {
                return rs.getInt("total");
            }
            return 0;
        } catch (SQLException e) {
            return 0;
        }
    }

    @Override
    public void cleanupOldPlayers(int days) {
        String sql = "DELETE FROM joinmessage_players WHERE julianday('now') - julianday(last_join) > ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, days);
            int deleted = stmt.executeUpdate();
        } catch (SQLException e) {
        }
    }
}