package com.goneworlds.core.agora.hero.selection.leave;

import com.goneworlds.core.agora.hero.selection.HeroSelectionRepository;
import com.goneworlds.core.agora.queue.QueueMessageSender;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionLeaveService {
    private final Plugin plugin;
    private final QueueMessageSender queueMessageSender;
    private final HeroSelectionRepository heroSelectionRepository;

    @Inject
    public HeroSelectionLeaveService(
            Plugin plugin,
            QueueMessageSender queueMessageSender,
            HeroSelectionRepository heroSelectionRepository
    ) {
        this.plugin = plugin;
        this.queueMessageSender = queueMessageSender;
        this.heroSelectionRepository = heroSelectionRepository;
    }

    public void leaveHeroSelection(@NotNull Player player) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.plugin.getServer().getPluginManager().callEvent(new HeroSelectionLeaveEvent(player));
    }

    public void groupMemberLeaveHeroSelection(@NotNull Player player, @NotNull String memberName) {
        Preconditions.checkNotNull(player);
        Preconditions.checkNotNull(memberName);
        Preconditions.checkArgument(player.isConnected());

        this.heroSelectionRepository.deleteByPlayerId(player.getUniqueId());
        this.queueMessageSender.sendMessage(
                player,
                Component.text(memberName, NamedTextColor.GRAY)
                        .appendSpace()
                        .append(Component.text("has left the hero selection.", NamedTextColor.RED))
        );
    }
}
