package com.goneworlds.agora.common.scoreboard;

import com.goneworlds.agora.common.LobbyName;
import com.goneworlds.agora.common.global.GlobalPlayerCounter;
import com.goneworlds.core.bukkit.scoreboard.Scoreboard;
import com.goneworlds.core.bukkit.scoreboard.ScoreboardAdapter;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbyScoreboardAdapter implements ScoreboardAdapter {
    private final String lobbyName;
    private final GlobalPlayerCounter globalPlayerCounter;

    @Inject
    public LobbyScoreboardAdapter(
            @LobbyName String lobbyName,
            GlobalPlayerCounter globalPlayerCounter
    ) {
        this.lobbyName = lobbyName;
        this.globalPlayerCounter = globalPlayerCounter;
    }

    @Override
    public void onAssign(@NotNull Player player, @NotNull Scoreboard scoreboard) {
        scoreboard.title(Component.text("GONEWORLDS", NamedTextColor.GOLD, TextDecoration.BOLD));
        scoreboard.lines(List.of(
                Component.empty(),
                Component.text("Rank:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(Component.text("VIP", NamedTextColor.WHITE)),
                Component.text("Coins:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(Component.text("1000", NamedTextColor.WHITE)),
                Component.text("Level:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(Component.text("10", NamedTextColor.WHITE)),
                Component.empty(),
                Component.text("Lobby:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(Component.text(this.lobbyName, NamedTextColor.WHITE)),
                Component.text("Players:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(Component.text(this.globalPlayerCounter.count(), NamedTextColor.WHITE)),
                Component.empty(),
                Component.text("goneworlds.com", NamedTextColor.YELLOW)
        ));
    }
}
