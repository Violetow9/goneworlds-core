package com.goneworlds.core.agora.heroselection.join;

import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/5/25
 */

public class InternalErrorHeroSelectionJoinHandler implements HeroSelectionJoinHandler {

    @Override
    public void joinHeroSelection(@NotNull Player player) {
        player.sendMessage(Component.text("An internal error occurred while trying to join the hero selection. Please try again later."));
    }
}
