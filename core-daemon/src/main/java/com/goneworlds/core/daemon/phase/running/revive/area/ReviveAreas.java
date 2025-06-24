package com.goneworlds.core.daemon.phase.running.revive.area;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.Iterator;

/**
 * Created by Violetow9 on 4/4/25
 */

@RequiredArgsConstructor
public class ReviveAreas implements Iterable<ReviveArea> {
    private final Collection<ReviveArea> areas;

    @Override
    public @NotNull Iterator<ReviveArea> iterator() {
        return this.areas.iterator();
    }
}
