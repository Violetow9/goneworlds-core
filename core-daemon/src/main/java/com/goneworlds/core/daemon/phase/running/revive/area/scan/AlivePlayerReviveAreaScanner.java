package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import com.goneworlds.core.daemon.phase.running.eliminated.EliminatedService;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/4/25
 */

@RequiredArgsConstructor
public class AlivePlayerReviveAreaScanner implements ReviveAreaScanner {
    private final EliminatedService eliminatedService;

    @Override
    public boolean shouldScan(@NotNull UUID entityId) {
        return !this.eliminatedService.isEliminated(entityId);
    }
}
