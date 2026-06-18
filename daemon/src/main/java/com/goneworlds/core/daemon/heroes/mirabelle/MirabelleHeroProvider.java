package com.goneworlds.core.daemon.heroes.mirabelle;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroType;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.Inject;
import com.google.inject.Provider;

public class MirabelleHeroProvider implements Provider<Hero> {
    private final Kit kit;
    private final Abilities abilities;

    @Inject
    public MirabelleHeroProvider(
            @MirabelleHeroBinding Kit kit,
            @MirabelleHeroBinding Abilities abilities
    ) {
        this.kit = kit;
        this.abilities = abilities;
    }

    @Override
    public Hero get() {
        return new Hero(
                MirabelleHeroModule.HERO_ID,
                MirabelleHeroModule.HERO_ID.toLowerCase(),
                "Mirabelle",
                "Assassin Impérial",
                "Une gardienne de la nature dotée de pouvoirs druidiques. Elle peut guérir ses alliés, renforcer leurs capacités et invoquer des créatures de la nature pour combattre à leurs côtés",
                HeroType.SUPPORT,
                this.kit,
                this.abilities,
                Passives.empty()
        );
    }
}
