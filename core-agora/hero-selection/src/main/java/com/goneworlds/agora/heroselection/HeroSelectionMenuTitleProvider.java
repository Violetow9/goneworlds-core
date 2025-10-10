package com.goneworlds.agora.heroselection;

import com.goneworlds.core.bukkit.api.menu.MenuTitleProvider;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 10/10/25
 */

public class HeroSelectionMenuTitleProvider implements MenuTitleProvider {
    
    @Override
    public @NotNull Component getTitle(@NotNull Player player) {
        return text("\uF001" + "\uF003");
    }
}
