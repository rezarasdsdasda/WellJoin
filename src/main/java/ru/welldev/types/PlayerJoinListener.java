package ru.welldev.types;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import ru.welldev.module.JoinManager;

public class PlayerJoinListener implements Listener {
    private JoinManager joinManager;

    public PlayerJoinListener(JoinManager joinManager) {
        this.joinManager = joinManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        joinManager.handlePlayerJoin(event.getPlayer());
    }
}