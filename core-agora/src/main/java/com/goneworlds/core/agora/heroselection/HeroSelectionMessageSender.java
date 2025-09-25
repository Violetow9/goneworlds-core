package com.goneworlds.core.agora.heroselection;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public class HeroSelectionMessageSender {
    private static final Component PREFIX = Component.text("[", NamedTextColor.GRAY)
            .append(Component.text("HeroSelection", NamedTextColor.YELLOW))
            .append(Component.text("]", NamedTextColor.GRAY))
            .appendSpace();

    public void sendMessage(@NotNull Player player, @NotNull HeroSelectionMessage message) {
        player.sendMessage(PREFIX.append(message.getMessage(player)));
    }
}
