package com.goneworlds.core.daemon.phase.running;

/**
 * Created by Violetow9 on 06/01/2025
 */

public class RunningGameTask implements Runnable {

    @Override
    public void run() {
        /*
        this.tick++;

        // Update sidebars
        String gameTimeInMMSS = String.format("%02d:%02d",
                (this.tick % 3600) / 60,
                this.tick % 60
        );

        long playersRemaining = this.teamService.getAllTeams().stream()
                .flatMap(team -> team.players().stream())
                .filter(player -> this.deathService.isAlive(player.id()))
                .count();

        /*
        for (Map.Entry<UUID, Scoreboard> entry : this.scoreboardService.allScoreboards()) {
            Scoreboard scoreboard = entry.getValue();

            scoreboard.line(1, Component.text("Game time: ", NamedTextColor.WHITE)
                    .append(Component.text(gameTimeInMMSS, NamedTextColor.GOLD))
            );

            scoreboard.line(3, Component.text("Players: ", NamedTextColor.WHITE)
                    .append(Component.text(playersRemaining, NamedTextColor.GOLD))
            );
        }

         */
    }
}
