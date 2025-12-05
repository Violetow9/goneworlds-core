package com.goneworlds.agora.heroselection.join;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 (Paquito) on 12/05/2024
 */

@Singleton
public class JoinHotbarButtonAdapter implements HotbarButtonAdapter {
    private final JoinService joinService;
    private final ItemStack item;

    @Inject
    public JoinHotbarButtonAdapter(JoinService joinService) {
        this.joinService = joinService;
        this.item = ItemStack.of(Material.DIAMOND_SWORD);
        this.item.editMeta(meta -> {
            meta.customName(text("Play", NamedTextColor.GREEN)
                    .appendSpace()
                    .append(text("(Right Click)", NamedTextColor.GRAY))
            );
            meta.addItemFlags(ItemFlag.values());
            meta.lore(List.of(
                    Component.empty(),
                    text("Right-click to join the hero selection queue", NamedTextColor.YELLOW)
            ));
        });
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        return this.item.clone();
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        this.joinService.joinHeroSelection(clickContext.player());
    }
}
