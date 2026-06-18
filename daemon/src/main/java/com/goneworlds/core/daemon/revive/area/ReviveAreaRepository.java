package com.goneworlds.core.daemon.revive.area;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Collection;
import java.util.List;

@RequiredArgsConstructor
public class ReviveAreaRepository {
    private final List<ReviveArea> areas;

    public @NotNull Collection<ReviveArea> getAll() {
        return this.areas;
    }
}
