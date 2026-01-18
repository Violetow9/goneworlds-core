package com.goneworlds.core.daemon.heroes.niamh;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class NiamhAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "blessing_of_the_white_lantern",
                        "Blessing of the White Lantern",
                        "Summon a holy lantern above you. Enemies inside its radius are given weakness, while allies inside are given resistance and fire resistance",
                        20,
                        AbilityType.SHIELD,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Niamh_BlessingOfTheWhiteLantern_Cast")
                ),
                new Ability(
                        "divine_cross",
                        "Divine Cross",
                        "You summon a holy cross on the ground, dealing damage to all enemies in the area, pushing them back. Allies within the range of the cross receive healing and speed boost",
                        20,
                        AbilityType.CONTROL,
                        KitItemAction.LEFT_CLICK,
                        new MythicMobsAbilityEffect("Niamh_DivineCross_Cast")
                ),
                new Ability(
                        "divine_punishment",
                        "Divine Punishment",
                        "The glory of god is shown through you. You obtain glowing and invulnerability. All allies nearby gain contant healing and strength. All enemies nearby are blasted with blinding light, afflicting weakness, slowness, and blindness. They are dealt huge amounts of damage and stunned from witnessing the embodiment of god himself. You cannot cast any other spell while you’re the embodiment of god, instead, your speed increases",
                        20,
                        AbilityType.HEAL,
                        KitItemAction.SHIFT_LEFT_CLICK,
                        new MythicMobsAbilityEffect("Niamh_DivinePunishment_Cast")
                )
        ));
    }
}
