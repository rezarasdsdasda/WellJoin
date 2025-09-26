package ru.welldev.module.enums;

public enum ItemGiveType {
    ALWAYS,
    FIRST_JOIN,
    NEVER;

    public static ItemGiveType fromString(String name) {
        try {
            return ItemGiveType.valueOf(name.toUpperCase());
        } catch (IllegalArgumentException e) {
            return NEVER;
        }
    }
    }