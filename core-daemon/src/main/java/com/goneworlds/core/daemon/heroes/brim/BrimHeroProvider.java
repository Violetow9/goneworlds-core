package com.goneworlds.core.daemon.heroes.brim;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroType;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.Inject;
import com.google.inject.Provider;

public class BrimHeroProvider implements Provider<Hero> {
    private final Kit kit;
    private final Abilities abilities;

    @Inject
    public BrimHeroProvider(
            @BrimHeroBinding Kit kit,
            @BrimHeroBinding Abilities abilities
    ) {
        this.kit = kit;
        this.abilities = abilities;
    }

    @Override
    public Hero get() {
        return new Hero(
                BrimHeroModule.HERO_ID,
                BrimHeroModule.HERO_ID.toLowerCase(),
                "Brim",
                "Le Golem",
                "Un génie de la mécanique qui crée des gadgets et des machines ingénieuses. Archimède peut déployer des tourelles de défense, des drones de reconnaissance et des pièges astucieux pour prendre l'avantage lors des combats",
                HeroType.TANK,
                this.kit,
                this.abilities,
                Passives.empty()
        );
    }
}
