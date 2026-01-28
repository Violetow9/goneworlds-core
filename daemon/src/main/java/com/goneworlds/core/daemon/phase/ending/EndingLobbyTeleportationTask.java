package com.goneworlds.core.daemon.phase.ending;

import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.daemon.phase.Phase;
import com.goneworlds.core.daemon.phase.PhaseService;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Entity;
import org.bukkit.plugin.Plugin;

import java.util.stream.Collectors;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 13/01/2025
 */

@Singleton
public class EndingLobbyTeleportationTask implements CountdownTask {
    private final Plugin plugin;
    private final PhaseService phaseService;
    private final EndingLobbyTeleporter endingLobbyTeleporter;

    @Inject
    public EndingLobbyTeleportationTask(
            Plugin plugin,
            PhaseService phaseService,
            EndingLobbyTeleporter endingLobbyTeleporter
    ) {
        this.plugin = plugin;
        this.endingLobbyTeleporter = endingLobbyTeleporter;
        this.phaseService = phaseService;
    }

    @Override
    public void onTick(int tick) {
        this.plugin.getServer().sendActionBar(text("Teleportation to the lobby in", NamedTextColor.WHITE)
                .appendSpace()
                .append(text(tick, NamedTextColor.RED))
                .appendSpace()
                .append(text("seconds", NamedTextColor.YELLOW))
        );
    }

    @Override
    public void complete() {
        this.endingLobbyTeleporter.teleportPlayersToLobby(this.plugin.getServer().getOnlinePlayers()
                .stream()
                .map(Entity::getUniqueId)
                .collect(Collectors.toSet()));
        this.phaseService.changePhase(Phase.TERMINATED);
    }
}
