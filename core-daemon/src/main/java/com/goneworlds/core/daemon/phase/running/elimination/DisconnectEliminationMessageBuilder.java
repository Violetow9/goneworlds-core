package com.goneworlds.core.daemon.phase.running.elimination;

import com.goneworlds.core.daemon.player.GamePlayer;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 3/19/25
 */

public class DisconnectEliminationMessageBuilder implements EliminationMessageBuilder {

    @Override
    public @NotNull Component createEliminationMessage(@NotNull GamePlayer gamePlayer) {
        return gamePlayer.teamPrefixDisplayName()
                .append(Component.space())
                .append(Component.text("died (Disconnected)", NamedTextColor.WHITE));
    }
}
