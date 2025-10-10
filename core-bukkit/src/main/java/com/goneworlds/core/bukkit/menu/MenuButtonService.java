package com.goneworlds.core.bukkit.menu;

import com.goneworlds.core.bukkit.api.menu.MenuButtonClick;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickContext;
import com.goneworlds.core.bukkit.api.menu.MenuButtonClickHandler;
import com.google.inject.Inject;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 5/22/24
 */

public class MenuButtonService {
    private final MenuRepository menuRepository;

    @Inject
    public MenuButtonService(MenuRepository menuRepository) {
        this.menuRepository = menuRepository;
    }

    public boolean handleClick(@NotNull Player player, @NotNull MenuButtonClick click) {
        MenuEntry menuEntry = this.menuRepository
                .findByPlayerId(player.getUniqueId())
                .orElseThrow();

        int slot = click.rawSlot();
        MenuButtonClickHandler clickHandler = menuEntry.contents().get(slot).orElse(null);
        if (clickHandler == null) {
            return false;
        }

        MenuButtonClickContext clickContext = new MenuButtonClickContext(
                menuEntry.menu(),
                player,
                click
        );
        clickHandler.onClick(clickContext);
        return true;
    }
}
