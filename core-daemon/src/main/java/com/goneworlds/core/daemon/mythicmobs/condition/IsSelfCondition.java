package com.goneworlds.core.daemon.mythicmobs.condition;

import com.google.inject.Singleton;
import io.lumine.mythic.api.adapters.AbstractEntity;
import io.lumine.mythic.api.skills.conditions.IEntityComparisonCondition;
import io.lumine.mythic.bukkit.BukkitAdapter;
import org.bukkit.entity.Entity;
import org.bukkit.entity.Player;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class IsSelfCondition implements IEntityComparisonCondition {
    private static final Logger LOGGER = LoggerFactory.getLogger(IsSelfCondition.class);

    @Override
    public boolean check(AbstractEntity caster, AbstractEntity target) {
        Entity casterEntity = BukkitAdapter.adapt(caster);
        Entity targetEntity = BukkitAdapter.adapt(target);

        LOGGER.info("IsSelfCondition check - Caster: {} ({}), Target: {} ({})",
                casterEntity.getName(),
                casterEntity.getType(),
                targetEntity.getName(),
                targetEntity.getType());

        // Both must be players
        if (!(casterEntity instanceof Player casterPlayer)) {
            LOGGER.info("IsSelfCondition: Caster is not a player, returning false");
            return false;
        }
        if (!(targetEntity instanceof Player targetPlayer)) {
            LOGGER.info("IsSelfCondition: Target is not a player, returning false");
            return false;
        }

        boolean result = casterPlayer.getUniqueId().equals(targetPlayer.getUniqueId());
        LOGGER.info("IsSelfCondition: {} == {} ? {}",
                casterPlayer.getName(), targetPlayer.getName(), result);
        return result;
    }
}