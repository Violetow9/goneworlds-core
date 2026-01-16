package com.goneworlds.core.daemon.passive;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.NonNull;

import java.util.Iterator;
import java.util.List;

@RequiredArgsConstructor
public class Passives implements Iterable<Passive> {
    private final List<Passive> passives;

    @Override
    public @NonNull Iterator<Passive> iterator() {
        return this.passives.iterator();
    }
}
