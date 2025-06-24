package com.goneworlds.core.agora.hero;

import com.goneworlds.core.agora.hero.selection.HeroSelectionCommonModule;
import com.goneworlds.core.common.postloadtask.PostLoadTask;
import com.google.inject.AbstractModule;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class HeroCommonModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(HeroRepository.class).to(InMemoryHeroRepository.class).in(Singleton.class);
        bind(HeroService.class).in(Singleton.class);

        Multibinder<PostLoadTask> postLoadTaskMultibinder = Multibinder.newSetBinder(binder(), PostLoadTask.class);
        postLoadTaskMultibinder.addBinding().to(HeroRemoteFetchTask.class).in(Singleton.class);

        install(new HeroSelectionCommonModule());
    }
}
