package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.common.serialization.GsonSerializationService;
import com.goneworlds.core.daemon.ability.cooldown.CooldownRepository;
import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
import com.goneworlds.core.daemon.ability.cooldown.InMemoryCooldownRepository;
import com.goneworlds.core.daemon.ability.effect.AbilityEffectFactory;
import com.goneworlds.core.daemon.ability.trigger.AbilityTriggerListener;
import com.goneworlds.core.daemon.phase.running.RunningBinding;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class AbilityModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(AbilityRepository.class).to(InMemoryAbilityRepository.class);
        bind(AbilityService.class);
        bind(CooldownRepository.class).to(InMemoryCooldownRepository.class);
        bind(CooldownService.class);
        bind(AbilityEffectFactory.class);

        Multibinder<Listener> listenerMultibinder = Multibinder.newSetBinder(
                binder(),
                Listener.class,
                RunningBinding.class
        );
        listenerMultibinder.addBinding().to(AbilityTriggerListener.class);
    }

    @Provides
    @Singleton
    public AbilityConfig provideAbilityConfig(
            Plugin plugin,
            GsonSerializationService gsonSerializationService
    ) throws IOException {
        File file = new File(plugin.getDataFolder(), "abilities.json");
        try (FileReader fileReader = new FileReader(file)) {
            return gsonSerializationService.fromReader(fileReader, AbilityConfig.class);
        }
    }
}
