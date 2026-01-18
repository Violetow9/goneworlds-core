package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.kit.KitItemAction;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.Iterator;
import java.util.List;

@RequiredArgsConstructor
public class Abilities implements Iterable<Ability> {
    private final List<Ability> abilities;

    @Override
    public @NonNull Iterator<Ability> iterator() {
        return this.abilities.iterator();
    }

    public @NotNull List<Ability> findByAction(@NotNull KitItemAction action) {
        return this.abilities.stream()
                .filter(ability -> ability.triggerAction().equals(action))
                .toList();
    }
}
