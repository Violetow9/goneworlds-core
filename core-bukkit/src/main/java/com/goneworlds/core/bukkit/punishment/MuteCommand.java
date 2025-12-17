package com.goneworlds.core.bukkit.punishment;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileRepository;
import com.goneworlds.core.bukkit.role.Role;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static java.util.Arrays.copyOfRange;
import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 12/17/25
 */

@Singleton
public class MuteCommand extends Command {
    private static final Logger LOGGER = LoggerFactory.getLogger(MuteCommand.class);

    private final PlayerProfileRepository playerProfileRepository;
    private final PunishmentService punishmentService;

    @Inject
    public MuteCommand(
            PlayerProfileRepository playerProfileRepository,
            PunishmentService punishmentService
    ) {
        super("mute");
        this.playerProfileRepository = playerProfileRepository;
        this.punishmentService = punishmentService;
    }

    @Override
    public boolean execute(@NotNull CommandSender sender, @NotNull String commandLabel, @NotNull String @NotNull [] args) {
        if (!(sender instanceof Player player)) {
            return true;
        }

        PlayerProfile profile = this.playerProfileRepository.getById(player.getUniqueId()).orElseThrow(() -> {
            LOGGER.error("Failed to fetch PlayerProfile for player {}", player.getUniqueId());
            return new IllegalStateException("Failed to fetch PlayerProfile");
        });

        if (profile.role().isLessThan(Role.MODERATOR)) {
            player.sendMessage(text("You do not have permission to use this command.", NamedTextColor.RED));
            return true;
        }

        if (args.length < 2) {
            player.sendMessage(text("Usage: /mute <player> <duration> <reason>", NamedTextColor.RED));
            return true;
        }

        String targetName = args[0];
        String duration = args[1];
        String reason = String.join(" ", copyOfRange(args, 2, args.length));

        player.sendMessage(text("Muting player " + targetName + " for " + duration + " because: " + reason, NamedTextColor.GREEN));
        this.punishmentService.punish(profile, targetName);

        return true;
    }
}
