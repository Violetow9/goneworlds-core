package com.goneworlds.core.daemon.revive.area;

import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanResult;
import com.goneworlds.core.daemon.revive.area.scan.ReviveAreaScanner;
import org.bukkit.Location;
import org.bukkit.World;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 2/5/25
 */

public interface ReviveArea {
    @NotNull ReviveAreaScanResult scan(@NotNull ReviveAreaScanner scanner);

    @NotNull World getWorld();

    @NotNull Location getCenter();
}
