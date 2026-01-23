package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveConfig;
import com.goneworlds.core.daemon.revive.ReviveEntry;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.TextDisplay;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ReviveDisplayUtil {

    public static void setDisplayTitle(@NotNull TextDisplay display, @NotNull List<GamePlayer> targets) {
        display.text(targets.isEmpty() ?
                Component.text("All of your teammates are alive!", NamedTextColor.GREEN) :
                Component.text("Which player would you like to revive?", NamedTextColor.WHITE));
    }

    public static void setProgressionText(
            @NotNull TextDisplay display,
            @NotNull ReviveEntry reviveEntry,
            @NotNull ReviveConfig reviveConfig
    ) {
        int remainingSeconds = getRemainingSeconds(reviveEntry, reviveConfig);
        display.text(Component.text(
                "Reviving " + reviveEntry.target().name() + "... " + remainingSeconds + "s",
                NamedTextColor.YELLOW
        ));
    }

    public static @NotNull Component getProgressionActionBar(
            @NotNull ReviveEntry reviveEntry,
            @NotNull ReviveConfig reviveConfig
    ) {
        int remainingSeconds = getRemainingSeconds(reviveEntry, reviveConfig);
        return Component.text(
                "Do not leave area! " + remainingSeconds + " seconds remaining",
                NamedTextColor.RED
        );
    }

    private static int getRemainingSeconds(@NotNull ReviveEntry reviveEntry, @NotNull ReviveConfig reviveConfig) {
        int currentTicks = reviveEntry.progression().get();
        int requiredTicks = reviveConfig.requiredTicksToRevive();
        int tickInterval = reviveConfig.tickInterval();
        int remainingTicks = requiredTicks - currentTicks;
        return (remainingTicks * tickInterval) / 20; // 20 ticks per second
    }
}
