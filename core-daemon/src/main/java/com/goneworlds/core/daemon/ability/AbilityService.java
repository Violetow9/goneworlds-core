package com.goneworlds.core.daemon.ability;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Singleton
public class AbilityService {
    private static final Logger LOGGER = LoggerFactory.getLogger(AbilityService.class);

    private final PlayerAdapter playerAdapter;

    @Inject
    public AbilityService(PlayerAdapter playerAdapter) {
        this.playerAdapter = playerAdapter;
    }

    public void execute(@NotNull GamePlayer gamePlayer, @NotNull Ability ability) {
        Player player = this.playerAdapter.fromUuid(gamePlayer.id()).orElseThrow();

        ability.effect().execute(player, gamePlayer, ability);
        LOGGER.debug("Player {} executed ability {}", gamePlayer.name(), ability.id());
    }
}
