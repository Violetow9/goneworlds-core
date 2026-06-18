package com.goneworlds.core.daemon.heroes.selene;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroType;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.Inject;
import com.google.inject.Provider;

public class SeleneHeroProvider implements Provider<Hero> {
    private final Kit kit;
    private final Abilities abilities;
    private final Passives passives;

    @Inject
    public SeleneHeroProvider(
            @SeleneHeroBinding Kit kit,
            @SeleneHeroBinding Abilities abilities,
            @SeleneHeroBinding Passives passives
    ) {
        this.kit = kit;
        this.abilities = abilities;
        this.passives = passives;
    }

    @Override
    public Hero get() {
        return new Hero(
                SeleneHeroModule.HERO_ID,
                SeleneHeroModule.HERO_ID.toLowerCase(),
                "Selene",
                "La Paladine",
                "Une druidesse qui canalise l'énergie des éléments pour protéger la nature. Elle peut invoquer des animaux sauvages pour combattre à ses côtés et guérir les blessures de ses alliés.",
                HeroType.TANK,
                this.kit,
                this.abilities,
                this.passives
        );
    }
}
