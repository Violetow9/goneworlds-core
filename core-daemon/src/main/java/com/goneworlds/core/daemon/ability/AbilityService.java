package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class AbilityService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AbilityService.class);

    public void execute(@NotNull GamePlayer gamePlayer, @NotNull Ability ability) {
        ability.effect().execute(gamePlayer, ability);
        LOGGER.debug("Player {} executed ability {}", gamePlayer.name(), ability.id());
    }
}
