package com.goneworlds.core.daemon.revive.progression;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

@Singleton
public class SendMessageReviveProgressionObserver implements ReviveProgressionObserver {
    private final PlayerAdapter playerAdapter;

    @Inject
    public SendMessageReviveProgressionObserver(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void onProgressionUpdated(@NotNull ReviveEntry reviveEntry) {
        Player player = this.playerAdapter.fromUuid(reviveEntry.initiator().id()).orElseThrow();
        player.sendMessage(Component.text("Revive progress: " + reviveEntry.progression().get()));
    }
}
