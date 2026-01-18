package com.goneworlds.core.daemon.heroes.mirabelle;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.ability.Ability;
import com.goneworlds.core.daemon.ability.AbilityType;
import com.goneworlds.core.daemon.ability.effect.MythicMobsAbilityEffect;
import com.goneworlds.core.daemon.kit.KitItemAction;
import com.google.inject.Provider;

import java.util.List;

public class MirabelleAbilitiesProvider implements Provider<Abilities> {
    @Override
    public Abilities get() {
        return new Abilities(List.of(
                new Ability(
                        "angelic_serenade",
                        "Angelic Serenade",
                        "Summon an angel that creates a healing aura under him, healing allies inside the area",
                        20,
                        AbilityType.SHIELD,
                        KitItemAction.RIGHT_CLICK,
                        new MythicMobsAbilityEffect("Mirabelle_AngelicSerenade_Cast")
                ),
                new Ability(
                        "rhapsody",
                        "Rhapsody",
                        "Turn the tempo faster with the help of birds, applying speed to you and nearby allies",
                        20,
                        AbilityType.DAMAGE,
                        KitItemAction.LEFT_CLICK,
                        new MythicMobsAbilityEffect("Mirabelle_Rhapsody_Cast")
                ),
                new Ability(
                        "symphony_of_destruction",
                        "Symphony of Destruction",
                        "Summon a circle of melodies, slowing all targets inside the area. The clef in the middle of the circle creates a destructive explosion after some time, levitating targets inside",
                        20,
                        AbilityType.CONTROL,
                        KitItemAction.SHIFT_LEFT_CLICK,
                        new MythicMobsAbilityEffect("Mirabelle_SymphonyOfDestruction_Cast")
                )
        ));
    }
}
