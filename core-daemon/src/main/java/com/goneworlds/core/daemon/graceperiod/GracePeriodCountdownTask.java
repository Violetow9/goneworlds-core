package com.goneworlds.core.daemon.graceperiod;

import com.goneworlds.core.bukkit.listener.ListenerRegistrationService;
import com.goneworlds.core.bukkit.scheduler.CountdownTask;
import com.goneworlds.core.daemon.world.WorldService;
import com.goneworlds.core.daemon.world.WorldType;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.World;
import org.bukkit.plugin.Plugin;

import java.util.List;
import java.util.concurrent.TimeUnit;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 17/01/2025
 */

@Singleton
public class GracePeriodCountdownTask implements CountdownTask {
    private static final List<Integer> BROADCAST_SECONDS = List.of(30, 15, 10, 5);
    private static final List<Integer> BROADCAST_MINUTES = List.of(10, 5, 2, 1);

    private final Plugin plugin;
    private final ListenerRegistrationService listenerRegistrationService;
    private final WorldService worldService;
    private final GracePeriodListener gracePeriodListener;

    @Inject
    public GracePeriodCountdownTask(
            Plugin plugin,
            ListenerRegistrationService listenerRegistrationService,
            WorldService worldService,
            GracePeriodListener gracePeriodListener
    ) {
        this.plugin = plugin;
        this.listenerRegistrationService = listenerRegistrationService;
        this.worldService = worldService;
        this.gracePeriodListener = gracePeriodListener;
    }

    @Override
    public void onTick(int tick) {
        Component message = text("Grace period will end in", NamedTextColor.WHITE)
                .appendSpace();

        if (tick >= 60) {
            int minutesRemaining = (int) TimeUnit.SECONDS.toMinutes(tick);
            if (BROADCAST_MINUTES.contains(minutesRemaining)) {
                this.plugin.getServer().sendActionBar(message
                        .append(text(minutesRemaining, NamedTextColor.RED))
                        .appendSpace()
                        .append(text("minutes!", NamedTextColor.WHITE))
                );
            }
            return;
        }

        if (BROADCAST_SECONDS.contains(tick)) {
            this.plugin.getServer().sendActionBar(message.
                    append(text(tick, NamedTextColor.RED))
                    .appendSpace()
                    .append(text("seconds!", NamedTextColor.WHITE))
            );
        }
    }

    @Override
    public void complete() {
        this.listenerRegistrationService.unregisterListener(this.gracePeriodListener);
        this.plugin.getServer().sendActionBar(
                text("Grace period has", NamedTextColor.WHITE)
                        .appendSpace()
                        .append(text("ended!", NamedTextColor.RED))
        );
        World world = this.worldService.getWorld(WorldType.GAME);
        world.setPVP(true);
    }
}
