package ru.welldev.storage.join;

import ru.welldev.storage.IConfig;
import ru.welldev.storage.item.ItemConfig;

public class JoinConfig implements IConfig {
    private boolean enabled;
    private String message;
    private boolean titleEnabled;
    private String title;
    private String subtitle;
    private boolean actionBarEnabled;
    private String actionBarMessage;
    private ItemConfig itemConfig;
    private boolean logToConsole;

    public JoinConfig() {
        this.enabled = true;
        this.message = "&6Привет!";
        this.titleEnabled = false;
        this.title = "&aДобро пожаловать!";
        this.subtitle = "&eНа сервер!";
        this.actionBarEnabled = false;
        this.actionBarMessage = "&bПриятной игры!";
        this.itemConfig = new ItemConfig();
        this.logToConsole = false;
    }

    @Override
    public void reloadConfig() {
    }

    @Override
    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean enabled) { this.enabled = enabled; }

    @Override
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    @Override
    public boolean isTitleEnabled() { return titleEnabled; }
    public void setTitleEnabled(boolean titleEnabled) { this.titleEnabled = titleEnabled; }

    @Override
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    @Override
    public String getSubtitle() { return subtitle; }
    public void setSubtitle(String subtitle) { this.subtitle = subtitle; }

    @Override
    public boolean isActionBarEnabled() { return actionBarEnabled; }
    public void setActionBarEnabled(boolean actionBarEnabled) { this.actionBarEnabled = actionBarEnabled; }

    @Override
    public String getActionBarMessage() { return actionBarMessage; }
    public void setActionBarMessage(String actionBarMessage) { this.actionBarMessage = actionBarMessage; }

    @Override
    public ItemConfig getItemConfig() { return itemConfig; }
    public void setItemConfig(ItemConfig itemConfig) { this.itemConfig = itemConfig; }

    @Override
    public boolean isLogToConsole() { return logToConsole; }
    public void setLogToConsole(boolean logToConsole) { this.logToConsole = logToConsole; }
}