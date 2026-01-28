package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

@Singleton
public class SendMessageReviveAreaObserver implements ReviveAreaObserver {
    private final PlayerAdapter playerAdapter;

    @Inject
    public SendMessageReviveAreaObserver(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        this.playerAdapter.fromUuid(gamePlayer.id()).ifPresent(player ->
                player.sendMessage(Component.text("You have entered a revive area!", NamedTextColor.GREEN))
        );
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        this.playerAdapter.fromUuid(gamePlayer.id()).ifPresent(player ->
                player.sendMessage(Component.text("You have left the revive area.", NamedTextColor.RED))
        );
    }
}
