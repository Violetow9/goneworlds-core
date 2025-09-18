package com.goneworlds.core.bukkit.group;

import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/09/2025
 */

@RequiredArgsConstructor
public class TargetNotInGroupMessage implements GroupMessage {
    private final String targetName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        return Component.text("Player " + this.targetName + " is not in a group.", NamedTextColor.RED);
    }
}
