package com.goneworlds.core.agora.heroselection.waiting;

import com.goneworlds.core.agora.heroselection.HeroSelectionMessage;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;
import static net.kyori.adventure.text.format.NamedTextColor.YELLOW;

/**
 * Created by Violetow9 on 10/10/25
 */

public class WaitingMessage implements HeroSelectionMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return text("Please wait for all players to be ready...").color(YELLOW);
    }
}
