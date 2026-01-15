package com.goneworlds.core.daemon.ability.effect;

import org.jetbrains.annotations.NotNull;

public interface AbilityEffect {

    void execute(@NotNull AbilityEffectContext context);
}
