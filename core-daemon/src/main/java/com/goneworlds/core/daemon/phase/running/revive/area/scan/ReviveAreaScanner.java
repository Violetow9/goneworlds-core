package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 4/1/25
 */

public interface ReviveAreaScanner {
    boolean shouldScan(@NotNull UUID entityId);
}
