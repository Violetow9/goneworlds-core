package com.goneworlds.core.daemon.phase.running.revive.area;

import com.goneworlds.core.daemon.phase.running.revive.area.scan.ReviveAreaScanResult;
import com.goneworlds.core.daemon.phase.running.revive.area.scan.ReviveAreaScanner;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/5/25
 */

public interface ReviveArea {
    @NotNull ReviveAreaScanResult scan(@NotNull ReviveAreaScanner scanner);
}
