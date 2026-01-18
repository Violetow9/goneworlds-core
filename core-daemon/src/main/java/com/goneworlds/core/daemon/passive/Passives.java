package com.goneworlds.core.daemon.passive;

import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.Iterator;
import java.util.List;

@RequiredArgsConstructor
public class Passives implements Iterable<Passive> {
    private final List<Passive> passives;

    public static @NotNull Passives empty() {
        return new Passives(List.of());
    }

    @Override
    public @NonNull Iterator<Passive> iterator() {
        return this.passives.iterator();
    }
}
