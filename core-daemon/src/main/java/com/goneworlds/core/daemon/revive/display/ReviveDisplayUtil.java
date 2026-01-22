package com.goneworlds.core.daemon.revive.display;

import com.goneworlds.core.daemon.player.GamePlayer;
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
}
