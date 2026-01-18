package com.goneworlds.core.daemon.heroes.brim;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class BrimAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "chain_hook",
                        "Chain Hook",
                        "Throw a chain hook that pulls the target towards you\n",
                        20,
                        AbilityType.CONTROL,
                        KitItemAction.SHIFT_LEFT_CLICK,
                        new MythicMobsAbilityEffect("Brim_ChainHook_Cast")
                ),
                new Ability(
                        "shield_barrier",
                        "Shield Barrier",
                        "Summon 4 shield barriers that protect you and push away nearby targets. A shield will break if you get attacked but you don’t get any damage.",
                        20,
                        AbilityType.SHIELD,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Brim_ShieldBarrier_Cast")
                ),
                new Ability(
                        "judgement",
                        "Judgement",
                        "Charge forward with a huge shield that damages and stuns targets. You leap up and summon a huge judgement sword, smashing the surface and damaging + stunning nearby targets. The judgement sword lasts for 8 seconds and keeps on damaging nearby targets.",
                        20,
                        AbilityType.MOVEMENT,
                        KitItemAction.SHIFT_RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Brim_Judgement_Cast")
                )
        ));
    }
}
