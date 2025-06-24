package com.goneworlds.core.daemon.phase.running.revive;

import com.goneworlds.core.daemon.player.GamePlayer;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class CompositeReviveExecutor implements ReviveExecutor {
    private final List<ReviveExecutor> reviveExecutors;

    @Override
    public void revive(@NotNull GamePlayer executor, @NotNull GamePlayer target) {
        for (ReviveExecutor reviveExecutor : this.reviveExecutors) {
            reviveExecutor.revive(executor, target);
        }
    }
}
