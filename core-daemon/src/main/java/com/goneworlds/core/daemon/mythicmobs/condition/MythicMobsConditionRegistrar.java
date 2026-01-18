package com.goneworlds.core.daemon.mythicmobs.condition;

import com.google.inject.Inject;
import io.lumine.mythic.api.skills.conditions.ISkillCondition;
import io.lumine.mythic.bukkit.events.MythicConditionLoadEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;

/**
 * Registrar for custom MythicMobs conditions.
 * Handles both IEntityCondition (single entity) and IEntityComparisonCondition (caster vs target).
 */
public class MythicMobsConditionRegistrar implements Listener {
    private static final Logger LOGGER = LoggerFactory.getLogger(MythicMobsConditionRegistrar.class);

    private final Map<String, ISkillCondition> conditionMap;

    @Inject
    public MythicMobsConditionRegistrar(Map<String, ISkillCondition> conditionMap) {
        this.conditionMap = conditionMap;
        // Log all available conditions on construction
        LOGGER.info("MythicMobsConditionRegistrar initialized with {} conditions: {}",
                conditionMap.size(), conditionMap.keySet());
    }

    @EventHandler
    public void onMythicConditionLoad(MythicConditionLoadEvent event) {
        String conditionName = event.getConditionName().toLowerCase();
        ISkillCondition condition = this.conditionMap.get(conditionName);

        if (condition != null) {
            event.register(condition);
            LOGGER.info("Registered custom MythicMobs condition: {} -> {}",
                    conditionName, condition.getClass().getSimpleName());
        } else {
            // Only log at info level for conditions we don't handle (to avoid spam)
            LOGGER.info("Condition '{}' not found in custom registry (may be a built-in condition)",
                    conditionName);
        }
    }
}