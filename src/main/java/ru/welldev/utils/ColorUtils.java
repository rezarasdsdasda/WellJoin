package ru.welldev.utils;

import org.bukkit.ChatColor;

public class ColorUtils {

    public static String translateColors(String text) {
        return ChatColor.translateAlternateColorCodes('&', text);
    }

    public static String formatPlayerPlaceholders(String text, String playerName) {
        return text.replace("%player%", playerName);
    }
}