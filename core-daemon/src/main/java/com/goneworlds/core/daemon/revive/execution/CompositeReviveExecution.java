package com.goneworlds.core.daemon.revive.execution;

import com.goneworlds.core.daemon.revive.ReviveEntry;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 2/10/25
 */

@RequiredArgsConstructor
public class CompositeReviveExecution implements ReviveExecution {
    private final List<ReviveExecution> reviveExecutions;

    @Override
    public void revive(@NotNull ReviveEntry reviveEntry) {
        for (ReviveExecution reviveExecution : this.reviveExecutions) {
            reviveExecution.revive(reviveEntry);
        }
    }
}
