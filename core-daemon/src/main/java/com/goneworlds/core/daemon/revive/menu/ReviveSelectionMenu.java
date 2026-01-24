package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.*;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@RequiredArgsConstructor
public class ReviveSelectionMenu implements MenuOpenHandler, MenuTitleProvider, MenuCloseHandler {

    private final ReviveMenuService reviveMenuService;
    private final ReviveArea reviveArea;
    private final GamePlayer initiator;
    private final List<GamePlayer> teammates;

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        int slot = 0;
        for (GamePlayer teammate : this.teammates) {
            MenuButton button = MenuButton.ofAdapter(new ReviveMenuTeammateButton(
                    this.reviveMenuService,
                    this.reviveArea,
                    this.initiator,
                    teammate
            ));
            menu.set(slot, button);
            slot++;
        }
    }

    @Override
    public void onClose(@NotNull Player player) {
        // Entry removal is handled by ReviveMenuService.closeMenu()
    }

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Select Teammate to Revive", NamedTextColor.RED);
    }
}
