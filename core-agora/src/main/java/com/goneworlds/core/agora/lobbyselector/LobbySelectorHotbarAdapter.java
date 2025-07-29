package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.core.bukkit.hotbar.HashMapHotbarContents;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.goneworlds.core.bukkit.hotbar.HotbarButton;
import com.goneworlds.core.bukkit.hotbar.HotbarOptions;
import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 7/8/25
 */

@RequiredArgsConstructor
public class LobbySelectorHotbarAdapter implements HotbarAdapter {
    private final LobbySelectorHotbarButtonAdapter lobbySelectorHotbarButtonAdapter;

    @Override
    public void execute(@NotNull Player player, @NotNull HotbarOptions options, @NotNull HashMapHotbarContents contents) {
        contents.set(8, HotbarButton.of(player, this.lobbySelectorHotbarButtonAdapter));
    }
}
