package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.ability.effect.AbilityEffect;
import com.goneworlds.core.daemon.ability.effect.AbilityEffectContext;
import com.goneworlds.core.daemon.ability.effect.AbilityEffectFactory;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.util.RayTraceResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Optional;

@Singleton
public class AbilityService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AbilityService.class);
    private static final double TARGET_RANGE = 20.0;

    private final AbilityRepository abilityRepository;
    private final AbilityEffectFactory abilityEffectFactory;

    @Inject
    public AbilityService(
            AbilityRepository abilityRepository,
            AbilityEffectFactory abilityEffectFactory
    ) {
        this.abilityRepository = abilityRepository;
        this.abilityEffectFactory = abilityEffectFactory;
    }

    public @NotNull Optional<Ability> findById(@NotNull String id) {
        return this.abilityRepository.findById(id);
    }

    public @NotNull List<Ability> findAll() {
        return this.abilityRepository.findAll();
    }

    public void execute(@NotNull Player caster, @NotNull Ability ability) {
        AbilityEffect effect = this.abilityEffectFactory.create(ability.effect());

        AbilityEffectContext context = new AbilityEffectContext(
                caster,
                ability,
                caster.getLocation(),
                getTargetEntity(caster)
        );

        effect.execute(context);

        LOGGER.debug("Player {} executed ability {}", caster.getName(), ability.id());
    }

    private @Nullable Entity getTargetEntity(@NotNull Player player) {
        RayTraceResult result = player.getWorld().rayTraceEntities(
                player.getEyeLocation(),
                player.getLocation().getDirection(),
                TARGET_RANGE,
                entity -> entity != player && entity instanceof LivingEntity
        );
        return result != null ? result.getHitEntity() : null;
    }
}
