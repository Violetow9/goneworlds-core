package com.goneworlds.core.daemon.kit;

import com.goneworlds.core.daemon.kit.identity.KitItemDropPreventionListener;
import com.goneworlds.core.daemon.kit.identity.KitItemIdentityService;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;

public class KitModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(KitRepository.class).to(InMemoryKitRepository.class);
        bind(KitService.class);
        bind(KitDistributionService.class);
        bind(KitItemIdentityService.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding().to(KitItemDropPreventionListener.class);
        listenerMultibinder.addBinding().to(KitItemActionListener.class);
    }
}
