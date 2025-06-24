package com.goneworlds.core.daemon.phase.running.revive.display;

import lombok.RequiredArgsConstructor;
import org.bukkit.entity.Display;

/**
 * Created by Violetow9 on 19/02/2025
 */

@RequiredArgsConstructor
public class BukkitReviveDisplayRemoveHandler implements ReviveDisplayRemoveHandler {
    private final Display display;

    @Override
    public void handleRemove() {
        this.display.remove();
    }
}
