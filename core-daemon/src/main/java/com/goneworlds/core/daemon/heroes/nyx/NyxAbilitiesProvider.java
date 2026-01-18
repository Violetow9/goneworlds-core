package com.goneworlds.core.daemon.heroes.nyx;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class NyxAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "shadow_teleport",
                        "Shadow Teleport",
                        "Leave your shadow and teleport a long distance forward. Recasting this skill within a few seconds will teleport you back to your shadow.\n",
                        20,
                        AbilityType.MOVEMENT,
                        KitItemAction.SHIFT_LEFT_CLICK,
                        new MythicMobsAbilityEffect("Nyx_ShadowTeleport_Cast")
                ),
                new Ability(
                        "shadow_walk",
                        "Shadow Walk",
                        "Gain speed and invisibility for 5 seconds and deal a huge bleeding damage on your next basic attack. Invisibility wears off when you attack\n",
                        20,
                        AbilityType.MOVEMENT,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Nyx_ShadowWalk_Cast")
                ),
                new Ability(
                        "blade_dance",
                        "Blade Dance",
                        "Teleport to different targets and slice them with your blade. This skill makes targets bleed\n",
                        20,
                        AbilityType.UTILITY,
                        KitItemAction.LEFT_CLICK,
                        new MythicMobsAbilityEffect("Nyx_BladeDance_Cast")
                )
        ));
    }
}
