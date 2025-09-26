package ru.welldev.storage;

import ru.welldev.storage.item.ItemConfig;

public interface IConfig {
    void reloadConfig();
    boolean isEnabled();
    String getMessage();
    boolean isTitleEnabled();
    String getTitle();
    String getSubtitle();
    boolean isActionBarEnabled();
    String getActionBarMessage();
    ItemConfig getItemConfig();
    boolean isLogToConsole();
}