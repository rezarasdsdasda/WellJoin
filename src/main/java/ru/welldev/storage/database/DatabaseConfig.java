package ru.welldev.storage.database;

import ru.welldev.module.database.enums.DatabaseType;

public class DatabaseConfig {
    private DatabaseType type;
    private String host;
    private int port;
    private String database;
    private String username;
    private String password;
    private boolean useSSL;
    private String sqliteFilename;

    public DatabaseConfig() {
        this.type = DatabaseType.SQLITE;
        this.host = "localhost";
        this.port = 3306;
        this.database = "minecraft";
        this.username = "root";
        this.password = "";
        this.useSSL = false;
        this.sqliteFilename = "playerdata.db";
    }

    public DatabaseType getType() { return type; }
    public void setType(DatabaseType type) { this.type = type; }

    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }

    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }

    public String getDatabase() { return database; }
    public void setDatabase(String database) { this.database = database; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isUseSSL() { return useSSL; }
    public void setUseSSL(boolean useSSL) { this.useSSL = useSSL; }

    public String getSqliteFilename() { return sqliteFilename; }
    public void setSqliteFilename(String sqliteFilename) { this.sqliteFilename = sqliteFilename; }

    public String getConnectionString() {
        switch (type) {
            case MYSQL:
                return String.format("jdbc:mysql://%s:%d/%s?useSSL=%b", host, port, database, useSSL);
            case SQLITE:
                return "jdbc:sqlite:" + sqliteFilename;
            case H2:
                return "jdbc:h2:./" + sqliteFilename;
            default:
                return "jdbc:sqlite:playerdata.db";
        }
    }
}