package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.revive.area.ReviveAreaObserver;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

public class ReviveDisplayAreaObserver implements ReviveAreaObserver {
    private final ReviveDisplayRepository reviveDisplayRepository;
    private final ReviveDisplayService reviveDisplayService;

    @Inject
    public ReviveDisplayAreaObserver(
            ReviveDisplayRepository reviveDisplayRepository,
            ReviveDisplayService reviveDisplayService
    ) {
        this.reviveDisplayRepository = reviveDisplayRepository;
        this.reviveDisplayService = reviveDisplayService;
    }

    @Override
    public void onEnter(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        this.reviveDisplayService.showReviveDisplay(gamePlayer, area);
    }

    @Override
    public void onLeave(@NotNull ReviveArea area, @NotNull GamePlayer gamePlayer) {
        ReviveDisplayEntry reviveDisplayEntry = this.reviveDisplayRepository
                .findByPlayerId(gamePlayer.id())
                .orElse(null);
        if (reviveDisplayEntry == null) {
            return;
        }

        this.reviveDisplayService.removeReviveDisplay(reviveDisplayEntry);
    }
}
