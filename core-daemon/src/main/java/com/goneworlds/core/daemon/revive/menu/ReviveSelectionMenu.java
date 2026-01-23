package com.goneworlds.core.daemon.revive.menu;

import com.goneworlds.core.bukkit.menu.*;
import com.goneworlds.core.daemon.player.GamePlayer;
import com.goneworlds.core.daemon.revive.ReviveEntryRepository;
import com.goneworlds.core.daemon.revive.area.ReviveArea;
import lombok.RequiredArgsConstructor;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.List;

@RequiredArgsConstructor
public class ReviveSelectionMenu implements MenuOpenHandler, MenuTitleProvider, MenuCloseHandler {

    private final ReviveEntryRepository reviveEntryRepository;
    private final ReviveArea reviveArea;
    private final GamePlayer initiator;
    private final List<GamePlayer> teammates;

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        for (GamePlayer teammate : this.teammates) {
            menu.add(MenuButton.ofAdapter(new TeammateReviveMenuButton(teammate)));
        }
    }

    @Override
    public void onClose(@NotNull Player player) {

    }

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return Component.text("Select Teammate to Revive", NamedTextColor.RED);
    }
}
