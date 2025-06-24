package com.goneworlds.core.daemon.phase.starting.bossbar;

import com.goneworlds.core.daemon.phase.PhaseObserver;
import com.goneworlds.core.daemon.phase.starting.StartingBinding;
import com.goneworlds.core.daemon.phase.starting.countdown.StartingCountdownHandler;
import com.google.inject.AbstractModule;
import com.google.inject.Provides;
import com.google.inject.Singleton;
import com.google.inject.multibindings.Multibinder;
import org.bukkit.NamespacedKey;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BossBar;
import org.bukkit.plugin.Plugin;

/**
 * Created by Violetow9 on 29/05/2025
 */

public class StartingBossbarModule extends AbstractModule {

    @Override
    protected void configure() {
        Multibinder
                .newSetBinder(binder(), StartingCountdownHandler.class)
                .addBinding()
                .to(StartingBossbarCountdownHandler.class)
                .in(Singleton.class);

        Multibinder
                .newSetBinder(binder(), PhaseObserver.class, StartingBinding.class)
                .addBinding()
                .to(StartingBossbarPhaseObserver.class)
                .in(Singleton.class);
    }

    @Provides
    @Singleton
    @StartingBinding
    public NamespacedKey provideBossBarKey(Plugin plugin) {
        return new NamespacedKey(plugin, "starting_bossbar");
    }

    @Provides
    @Singleton
    @StartingBinding
    public BossBar provideStartingBossBar(
            Plugin plugin,
            @StartingBinding NamespacedKey bossBarKey
    ) {
        return plugin.getServer().createBossBar(
                bossBarKey,
                null,
                BarColor.YELLOW,
                BarStyle.SOLID,
                BarFlag.DARKEN_SKY, BarFlag.CREATE_FOG
        );
    }
}
