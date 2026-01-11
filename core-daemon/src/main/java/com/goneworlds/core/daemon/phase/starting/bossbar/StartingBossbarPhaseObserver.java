package com.goneworlds.core.daemon.phase.starting.bossbar;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.starting.StartingBinding;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.Sound;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 22/01/2025
 */

@Singleton
public class StartingBossbarPhaseObserver implements PhaseObserver {
    private final Plugin plugin;
    private final BossBar bossBar;

    @Inject
    public StartingBossbarPhaseObserver(
            Plugin plugin,
            @StartingBinding BossBar bossBar
    ) {
        this.plugin = plugin;
        this.bossBar = bossBar;
    }

    @Override
    public void onStart() {
        for (Player player : this.plugin.getServer().getOnlinePlayers()) {
            player.playSound(
                    player,
                    Sound.ENTITY_EXPERIENCE_ORB_PICKUP,
                    0.2f,
                    0f
            );
            this.bossBar.addPlayer(player);
        }
    }

    @Override
    public void onEnd() {

    }
}
