package com.goneworlds.core.daemon.heroes.blaze;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class BlazeAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "healing_totem",
                        "Healing Totem",
                        "Summon a totem that heals nearby targets",
                        20,
                        AbilityType.HEAL,
                        KitItemAction.LEFT_CLICK,
                        new MythicMobsAbilityEffect("CryoPrison_Cast")
                ),
                new Ability(
                        "wind_totem",
                        "Wind Totem",
                        "Summon a totem that increases movement speed of nearby allies",
                        20,
                        AbilityType.UTILITY,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("MeteoOfDoomCross_Cast")
                ),
                new Ability(
                        "fire_totem",
                        "Fire Totem",
                        "Summon a totem that increases movement speed of nearby allies",
                        300,
                        AbilityType.UTILITY,
                        KitItemAction.SHIFT_LEFT_CLICK,
                        new MythicMobsAbilityEffect("BOSS_Mage_Flinch")
                ),
                new Ability(
                        "snow_totem",
                        "Snow Totem",
                        "Summon a totem that increases movement speed of nearby allies",
                        300,
                        AbilityType.UTILITY,
                        KitItemAction.SHIFT_RIGHT_CLICK,
                        new MythicMobsAbilityEffect("BOSS_Sorcery_Combo_DAMAGE")
                )
        ));
    }
}
