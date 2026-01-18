package com.goneworlds.core.daemon.heroes.selene;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class SeleneAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "unbreakable_will",
                        "Unbreakable Will",
                        "Summon a holy shield in front of you, lunge at the target location and push away enemies, stunning them.",
                        20,
                        AbilityType.MOVEMENT,
                        KitItemAction.SHIFT_LEFT_CLICK,
                        new MythicMobsAbilityEffect("Selene_UnbreakableWill_Cast")
                ),
                new Ability(
                        "heavenly_shield",
                        "Heavenly Shield",
                        "Give a heavenly shield to yourself and nearby allies. You don’t take any damage while you have the shield.",
                        20,
                        AbilityType.SHIELD,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Selene_HeavenlyShield_Cast")
                ),
                new Ability(
                        "last_stand",
                        "Last Stand",
                        "Do a wide circle slash around you, pulling in nearby enemies. You summon your holy wings, leap back, and slam your hammer into the ground, setting enemies airborne. If the hit enemy is marked, it leaves behind a healing aura.",
                        20,
                        AbilityType.CONTROL,
                        KitItemAction.SHIFT_RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Selene_LastStand_Cast")
                ),
                new Ability(
                        "bound_seal",
                        "Bound Seal",
                        "Bind an enemy with chains, and summon a holy spear that pierces and marks an enemy.",
                        20,
                        AbilityType.CONTROL,
                        KitItemAction.LEFT_CLICK,
                        new MythicMobsAbilityEffect("Selene_BoundSeal_Cast")
                )
        ));
    }
}
