package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.selection.allow.AllowLeaderToQueueCommonModule;
import com.goneworlds.core.agora.hero.selection.confirm.HeroSelectionConfirmCommonModule;
import com.goneworlds.core.agora.hero.selection.join.HeroSelectionJoinCommonModule;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveCommonModule;
import com.goneworlds.core.agora.hero.selection.select.primary.SelectPrimaryHeroCommonModule;
import com.goneworlds.core.agora.hero.selection.select.secondary.SelectSecondaryHeroCommonModule;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroSelectionCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroSelectionRepository.class).to(InMemoryHeroSelectionRepository.class).in(Singleton.class);

        install(new HeroSelectionJoinCommonModule());
        install(new HeroSelectionLeaveCommonModule());
        install(new SelectPrimaryHeroCommonModule());
        install(new SelectSecondaryHeroCommonModule());
        install(new HeroSelectionConfirmCommonModule());
        install(new AllowLeaderToQueueCommonModule());
    }
}
