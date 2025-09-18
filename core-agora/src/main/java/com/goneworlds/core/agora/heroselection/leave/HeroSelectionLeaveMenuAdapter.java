package com.goneworlds.core.agora.heroselection.leave;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuAdapter;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 9/8/25
 */

public class HeroSelectionLeaveMenuAdapter implements MenuAdapter {

    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return null;
    }

    @Override
    public void onOpen(@NotNull Player player, @NotNull Menu menu) {

    }
}
