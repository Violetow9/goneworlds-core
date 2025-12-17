package com.goneworlds.core.bukkit.punishment;

import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 12/17/25
 */

@Singleton
public class PunishmentMessageSender {

    public void sendMessage(@NotNull Player player, @NotNull PunishmentMessage message) {
        player.sendMessage(Component.newline().append(message.getMessage(player)).append(Component.newline()));
    }
}
