package com.goneworlds.core.bukkit.hotbar;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 on 08/01/2025
 */

@RequiredArgsConstructor
public class HashMapHotbarAdapter implements HotbarAdapter {
    private final Map<Integer, HotbarButtonAdapter> buttons;

    @Override
    public void execute(@NotNull Player player, @NotNull HotbarContents contents) {
        this.buttons.forEach(contents::set);
    }
}
