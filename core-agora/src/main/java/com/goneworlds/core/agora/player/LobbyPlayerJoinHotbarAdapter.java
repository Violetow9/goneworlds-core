package com.goneworlds.core.agora.player;

import com.goneworlds.core.agora.hero.selection.join.HeroSelectionJoinHotbarButtonAdapter;
import com.goneworlds.core.agora.lobbyselector.LobbySelectorHotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.Hotbar;
import com.goneworlds.core.bukkit.hotbar.HotbarAdapter;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/9/25
 */

public class LobbyPlayerJoinHotbarAdapter implements HotbarAdapter {
    private final HeroSelectionJoinHotbarButtonAdapter heroSelectionJoinHotbarButtonAdapter;
    private final LobbySelectorHotbarButtonAdapter lobbySelectorHotbarButtonAdapter;

    @Inject
    public LobbyPlayerJoinHotbarAdapter(
            HeroSelectionJoinHotbarButtonAdapter heroSelectionJoinHotbarButtonAdapter,
            LobbySelectorHotbarButtonAdapter lobbySelectorHotbarButtonAdapter
    ) {
        this.heroSelectionJoinHotbarButtonAdapter = heroSelectionJoinHotbarButtonAdapter;
        this.lobbySelectorHotbarButtonAdapter = lobbySelectorHotbarButtonAdapter;
    }

    @Override
    public void execute(@NotNull Player player, @NotNull Hotbar hotbar) {
        hotbar.set(0, this.heroSelectionJoinHotbarButtonAdapter);
        hotbar.set(8, this.lobbySelectorHotbarButtonAdapter);
    }
}
