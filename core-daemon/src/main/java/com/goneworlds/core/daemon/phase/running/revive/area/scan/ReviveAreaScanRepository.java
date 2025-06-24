package com.goneworlds.core.daemon.phase.running.revive.area.scan;

import com.goneworlds.core.daemon.phase.running.revive.area.ReviveArea;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;
import java.util.Set;

/**
 * Created by Violetow9 on 4/1/25
 */

public interface ReviveAreaScanRepository {
    @NotNull Optional<ReviveAreaScanResult> getByArea(@NotNull ReviveArea area);

    @NotNull Set<Map.Entry<ReviveArea, ReviveAreaScanResult>> getAll();

    void put(@NotNull ReviveArea area, @NotNull ReviveAreaScanResult scanResult);

    void remove(@NotNull ReviveArea area);

    void clear();
}
