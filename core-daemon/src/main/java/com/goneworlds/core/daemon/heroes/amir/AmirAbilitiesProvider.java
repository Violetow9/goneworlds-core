package com.goneworlds.core.daemon.heroes.amir;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class AmirAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "healing_totem",
                        "Healing Totem",
                        "Summon a totem that heals nearby targets",
                        300,
                        AbilityType.HEAL,
                        KitItemAction.LEFT_CLICK,
                        new MythicMobsAbilityEffect("amir_healing_totem")
                ),
                new Ability(
                        "wind_totem",
                        "Wind Totem",
                        "Summon a totem that increases movement speed of nearby allies",
                        300,
                        AbilityType.UTILITY,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("amir_wind_totem")
                )
        ));
    }
}
