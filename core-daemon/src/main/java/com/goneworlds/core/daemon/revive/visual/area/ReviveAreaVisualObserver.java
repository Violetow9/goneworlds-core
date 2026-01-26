package com.goneworlds.core.daemon.revive.visual.area;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

@Singleton
public class ReviveAreaVisualObserver implements ReviveAreaObserver {

    private final ReviveAreaVisualService visualService;

    @Inject
    public ReviveAreaVisualObserver(ReviveAreaVisualService visualService) {
        this.visualService = visualService;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        visualService.onPlayerEnterArea(area);
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        visualService.onPlayerLeaveArea(area);
    }
}