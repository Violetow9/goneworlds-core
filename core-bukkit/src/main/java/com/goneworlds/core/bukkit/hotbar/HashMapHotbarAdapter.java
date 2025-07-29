package com.goneworlds.core.bukkit.hotbar;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class HashMapHotbarAdapter implements HotbarAdapter {
    private final Map<Integer, HotbarButton> buttons;

    @Override
    public void execute(@NotNull Player player, @NotNull HotbarOptions options, @NotNull HashMapHotbarContents contents) {
        this.buttons.forEach(contents::set);
    }
}
