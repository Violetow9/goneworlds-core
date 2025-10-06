package com.goneworlds.agora.heroselection.leave;

import com.goneworlds.agora.heroselection.HeroSelectionMessage;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/26/25
 */

@RequiredArgsConstructor
public class LeaveSuccessMessage implements HeroSelectionMessage {
    private final String memberName;

    @Override
    public @NotNull Component getMessage(@NotNull Player player) {
        if (player.getName().equalsIgnoreCase(this.memberName)) {
            return Component.text("You have left the hero selection.", NamedTextColor.RED);
        }

        return Component.text(this.memberName, NamedTextColor.GRAY)
                .appendSpace()
                .append(Component.text("has left the hero selection.", NamedTextColor.RED));
    }
}
