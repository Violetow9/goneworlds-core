package com.goneworlds.core.agora.hero.selection;

import com.goneworlds.core.agora.hero.selection.allow.AllowLeaderToQueueDevelopmentModule;
import com.goneworlds.core.agora.hero.selection.confirm.HeroSelectionConfirmDevelopmentModule;
import com.goneworlds.core.agora.hero.selection.join.HeroSelectionJoinDevelopmentModule;
import com.goneworlds.core.agora.hero.selection.leave.HeroSelectionLeaveDevelopmentModule;
import com.goneworlds.core.agora.hero.selection.select.primary.SelectPrimaryHeroDevelopmentModule;
import com.goneworlds.core.agora.hero.selection.select.secondary.SelectSecondaryHeroDevelopmentModule;
import com.google.inject.AbstractModule;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroSelectionDevelopmentModule extends AbstractModule {

    @Override
    protected void configure() {
        install(new HeroSelectionJoinDevelopmentModule());
        install(new HeroSelectionLeaveDevelopmentModule());
        install(new SelectPrimaryHeroDevelopmentModule());
        install(new SelectSecondaryHeroDevelopmentModule());
        install(new HeroSelectionConfirmDevelopmentModule());
        install(new AllowLeaderToQueueDevelopmentModule());
    }
}
