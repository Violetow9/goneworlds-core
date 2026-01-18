package com.goneworlds.core.daemon.mythicmobs.condition;

import com.google.inject.AbstractModule;
import com.google.inject.multibindings.MapBinder;
import com.google.inject.multibindings.Multibinder;
import io.lumine.mythic.api.skills.conditions.ISkillCondition;
import org.bukkit.event.Listener;

public class MythicMobsConditionModule extends AbstractModule {

    @Override
    protected void configure() {
        MapBinder<String, ISkillCondition> conditionMapBinder = MapBinder.newMapBinder(
                binder(),
                String.class,
                ISkillCondition.class
        );
        conditionMapBinder.addBinding("isself").to(IsSelfCondition.class);
        conditionMapBinder.addBinding("isenemy").to(IsEnemyCondition.class);
        conditionMapBinder.addBinding("istargetable").to(IsTargetableCondition.class);
        conditionMapBinder.addBinding("isally").to(IsAllyCondition.class);

        Multibinder<Listener> listenerBinder = Multibinder.newSetBinder(binder(), Listener.class);
        listenerBinder.addBinding().to(MythicMobsConditionRegistrar.class);
    }
}
