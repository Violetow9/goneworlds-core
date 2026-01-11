package com.goneworlds.core.daemon.phase.starting.bossbar;

import com.goneworlds.core.daemon.phase.starting.StartingBinding;
import com.goneworlds.core.daemon.phase.starting.countdown.StartingCountdownHandler;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.bukkit.NamespacedKey;
import org.bukkit.boss.BossBar;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 4/29/25
 */

@Singleton
public class StartingBossbarCountdownHandler implements StartingCountdownHandler {
    private final Plugin plugin;
    private final BossBar bossBar;
    private final NamespacedKey bossBarKey;

    @Inject
    public StartingBossbarCountdownHandler(
            Plugin plugin,
            @StartingBinding BossBar bossBar,
            @StartingBinding NamespacedKey bossBarKey
    ) {
        this.plugin = plugin;
        this.bossBar = bossBar;
        this.bossBarKey = bossBarKey;
    }

    @Override
    public void onTick(int tick) {
        this.bossBar.setProgress((double) tick / 10);
    }

    @Override
    public void onComplete() {
        this.bossBar.removeAll();
        this.plugin.getServer().removeBossBar(this.bossBarKey);
    }
}
