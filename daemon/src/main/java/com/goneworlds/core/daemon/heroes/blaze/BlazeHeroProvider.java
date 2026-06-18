package com.goneworlds.core.daemon.heroes.blaze;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroType;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.Inject;
import com.google.inject.Provider;

public class BlazeHeroProvider implements Provider<Hero> {
    private final Kit kit;
    private final Abilities abilities;
    private final Passives passives;

    @Inject
    public BlazeHeroProvider(
            @BlazeHeroBinding Kit kit,
            @BlazeHeroBinding Abilities abilities,
            @BlazeHeroBinding Passives passives
    ) {
        this.kit = kit;
        this.abilities = abilities;
        this.passives = passives;
    }

    @Override
    public Hero get() {
        return new Hero(
                BlazeHeroModule.HERO_ID,
                "amir",
                "Amir",
                "Chaman",
                "Un aventurier énigmatique qui navigue entre les dimensions célestes. Il maîtrise l'art du vol et est armé d'une lance légère capable de projeter des éclairs. Sa rapidité et sa mobilité en font un adversaire difficile à toucher.\n",
                HeroType.DPS,
                this.kit,
                this.abilities,
                this.passives
        );
    }
}
