package ru.welldev.module.database.enums;

public enum DatabaseType {
    SQLITE("SQLite"),
    MYSQL("MySQL"),
    H2("H2");

    private final String displayName;

    DatabaseType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static DatabaseType fromString(String name) {
        try {
            return DatabaseType.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return SQLITE;
        }
    }
}