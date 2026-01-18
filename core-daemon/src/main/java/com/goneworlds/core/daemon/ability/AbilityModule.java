package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.ability.cooldown.CooldownRepository;
import com.goneworlds.core.daemon.ability.cooldown.CooldownService;
import com.goneworlds.core.daemon.ability.cooldown.InMemoryCooldownRepository;
import com.google.inject.AbstractModule;

public class AbilityModule extends AbstractModule {

    @Override
    protected void configure() {
        bind(AbilityService.class);
        bind(CooldownRepository.class).to(InMemoryCooldownRepository.class);
        bind(CooldownService.class);
        bind(AbilityKitItemActionHandler.class);
    }
}
