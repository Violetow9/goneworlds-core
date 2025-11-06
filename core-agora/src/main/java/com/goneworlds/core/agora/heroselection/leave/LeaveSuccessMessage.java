package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.agora.heroselection.HeroSelectionMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 9/26/25
 */

@RequiredArgsConstructor
public class LeaveSuccessMessage implements HeroSelectionMessage {
    private final String memberName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (player.getName().equalsIgnoreCase(this.memberName)) {
            return text("You have left the hero selection.", NamedTextColor.RED);
        }

        return text(this.memberName, NamedTextColor.GRAY)
                .appendSpace()
                .append(text("has left the hero selection.", NamedTextColor.RED));
    }
}
