package com.goneworlds.core.bukkit.menu;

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
        MenuEntry menuEntry = this.menuRepository.findByPlayerId(player.getUniqueId())
                .orElseThrow();

        int slot = click.rawSlot();
        MenuButton button = menuEntry.contents().get(slot).orElse(null);
        if (button == null) {
            return false;
        }

        MenuButtonClickContext clickContext = new MenuButtonClickContext(
                player,
                menuEntry.menu(),
                click
        );
        button.clickHandler().onClick(clickContext);
        return true;
    }
}
