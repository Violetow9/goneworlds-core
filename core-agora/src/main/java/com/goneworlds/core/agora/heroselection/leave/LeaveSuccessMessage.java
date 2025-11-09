package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.HeroSelectionMessage;
import com.goneworlds.core.bukkit.player.PlayerProfile;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 9/26/25
 */

public record LeaveSuccessMessage(
        @NotNull PlayerProfile target,
        @NotNull PlayerProfile leaver
) implements HeroSelectionMessage {
    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (this.target.id().equals(this.leaver.id())) {
            return text("You have left the hero selection.", NamedTextColor.RED);
        }

        return text(this.leaver.name().displayName(), NamedTextColor.GRAY)
                .appendSpace()
                .append(text("has left the hero selection.", NamedTextColor.RED));
    }
}
