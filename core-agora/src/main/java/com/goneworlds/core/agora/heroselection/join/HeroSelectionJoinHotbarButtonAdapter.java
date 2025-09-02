package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonAdapter;
import com.goneworlds.core.bukkit.hotbar.button.HotbarButtonClickContext;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 (Paquito) on 12/05/2024
 */

public class HeroSelectionJoinHotbarButtonAdapter implements HotbarButtonAdapter {
    private final HeroSelectionJoinService heroSelectionJoinService;

    @Inject
    public HeroSelectionJoinHotbarButtonAdapter(HeroSelectionJoinService heroSelectionJoinService) {
        this.heroSelectionJoinService = heroSelectionJoinService;
    }

    @Override
    public @NotNull ItemStack getItem(@NotNull Player player) {
        ItemStack itemStack = new ItemStack(Material.DIAMOND_SWORD);
        itemStack.editMeta(itemMeta -> {
            itemMeta.displayName(Component.text("Play", NamedTextColor.GREEN)
                    .append(Component.space())
                    .append(Component.text("(Right Click)", NamedTextColor.GRAY))
            );
            itemMeta.addItemFlags(ItemFlag.values());
            itemMeta.lore(List.of(
                    Component.empty(),
                    Component.text("Right-click to join the hero selection queue", NamedTextColor.YELLOW)
            ));
        });
        return itemStack;
    }

    @Override
    public void onClick(@NotNull HotbarButtonClickContext clickContext) {
        Player player = clickContext.player();
        player.sendActionBar(Component.text(
                "Opening hero selection...",
                NamedTextColor.YELLOW
        ));
        this.heroSelectionJoinService.playerJoinHeroSelection(player);
    }
}
