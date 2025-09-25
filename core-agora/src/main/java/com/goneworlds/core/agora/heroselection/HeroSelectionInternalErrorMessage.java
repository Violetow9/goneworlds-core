package com.goneworlds.core.agora.heroselection;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/25/25
 */

public class HeroSelectionInternalErrorMessage implements HeroSelectionMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("An internal error occurred. Please try again later.", NamedTextColor.RED);
    }
}
