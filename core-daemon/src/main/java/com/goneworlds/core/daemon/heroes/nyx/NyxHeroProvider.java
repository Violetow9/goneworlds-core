package com.goneworlds.core.daemon.heroes.nyx;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroType;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.Inject;
import com.google.inject.Provider;

public class NyxHeroProvider implements Provider<Hero> {
    private final Kit kit;
    private final Abilities abilities;

    @Inject
    public NyxHeroProvider(
            @NyxHeroBinding Kit kit,
            @NyxHeroBinding Abilities abilities
    ) {
        this.kit = kit;
        this.abilities = abilities;
    }

    @Override
    public Hero get() {
        return new Hero(
                NyxHeroModule.HERO_ID,
                NyxHeroModule.HERO_ID.toLowerCase(),
                "Nyx",
                "Assassin Impérial",
                "Une sorcière érudite spécialisée dans les enchantements et les sorts de divination. Elle peut lire les pensées de ses adversaires et manipuler les éléments environnants pour créer des illusions déroutantes.\n",
                HeroType.DPS,
                this.kit,
                this.abilities,
                Passives.empty()
        );
    }
}
