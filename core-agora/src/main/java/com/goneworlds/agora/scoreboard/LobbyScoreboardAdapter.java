package com.goneworlds.agora.scoreboard;

import com.goneworlds.agora.LobbyName;
import com.goneworlds.agora.global.GlobalPlayerCounter;
import com.goneworlds.agora.tablist.TablistRole;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.goneworlds.core.bukkit.scoreboard.Scoreboard;
import com.goneworlds.core.bukkit.scoreboard.ScoreboardAdapter;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbyScoreboardAdapter implements ScoreboardAdapter {
    private final String lobbyName;
    private final GlobalPlayerCounter globalPlayerCounter;
    private final PlayerProfileRepository playerProfileRepository;

    @Inject
    public LobbyScoreboardAdapter(
            @LobbyName String lobbyName,
            GlobalPlayerCounter globalPlayerCounter,
            PlayerProfileRepository playerProfileRepository
    ) {
        this.lobbyName = lobbyName;
        this.globalPlayerCounter = globalPlayerCounter;
        this.playerProfileRepository = playerProfileRepository;
    }

    @Override
    public void onAssign(@NotNull Player player, @NotNull Scoreboard scoreboard) {
        PlayerProfile playerProfile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow();

        scoreboard.title(text("GONEWORLDS", NamedTextColor.GOLD, TextDecoration.BOLD));
        scoreboard.lines(List.of(
                Component.empty(),
                text("Rank:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(TablistRole.resolve(playerProfile.role(), playerProfile.rank()).prefix()),
                text("Coins:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text("1000", NamedTextColor.WHITE)),
                text("Level:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text("10", NamedTextColor.WHITE)),
                Component.empty(),
                text("Lobby:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text(this.lobbyName, NamedTextColor.WHITE)),
                text("Players:", NamedTextColor.GREEN)
                        .appendSpace()
                        .append(text(this.globalPlayerCounter.count(), NamedTextColor.WHITE)),
                Component.empty(),
                text("goneworlds.com", NamedTextColor.YELLOW)
        ));
    }
}
