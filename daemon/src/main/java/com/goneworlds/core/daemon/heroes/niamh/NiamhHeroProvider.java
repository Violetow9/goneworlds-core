package com.goneworlds.core.daemon.heroes.niamh;

import com.goneworlds.core.daemon.ability.Abilities;
import com.goneworlds.core.daemon.hero.Hero;
import com.goneworlds.core.daemon.hero.HeroType;
import com.goneworlds.core.daemon.kit.Kit;
import com.goneworlds.core.daemon.passive.Passives;
import com.google.inject.Inject;
import com.google.inject.Provider;

public class NiamhHeroProvider implements Provider<Hero> {
    private final Kit kit;
    private final Abilities abilities;

    @Inject
    public NiamhHeroProvider(
            @NiamhHeroBinding Kit kit,
            @NiamhHeroBinding Abilities abilities
    ) {
        this.kit = kit;
        this.abilities = abilities;
    }

    @Override
    public Hero get() {
        return new Hero(
                NiamhHeroModule.HERO_ID,
                NiamhHeroModule.HERO_ID.toLowerCase(),
                "Niamh",
                "La Pretresse",
                "Un mage spécialisé dans les flammes et le feu. Il est capable de lancer des boules de feu dévastatrices, d'enflammer ses ennemis et de créer des murs de flammes pour contrôler le champ de bataille",
                HeroType.SUPPORT,
                this.kit,
                this.abilities,
                Passives.empty()
        );
    }
}
