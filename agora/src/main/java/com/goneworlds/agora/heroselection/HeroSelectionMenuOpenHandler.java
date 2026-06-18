package com.goneworlds.agora.heroselection;

import com.goneworlds.core.bukkit.menu.Menu;
import com.goneworlds.core.bukkit.menu.MenuButton;
import com.goneworlds.core.bukkit.menu.MenuOpenHandler;
import com.google.inject.Inject;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.SkullMeta;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static net.kyori.adventure.text.Component.text;

/**
 * Created by Violetow9 on 08/01/2025
 */

public class HeroSelectionMenuOpenHandler implements MenuOpenHandler {
    private static final Logger LOGGER = LoggerFactory.getLogger(HeroSelectionMenuOpenHandler.class);

    private final HeroSelectionRepository heroSelectionRepository;
    private final HeroSelectionFiller heroSelectionFiller;

    @Inject
    public HeroSelectionMenuOpenHandler(
            HeroSelectionRepository heroSelectionRepository,
            HeroSelectionFiller heroSelectionFiller
    ) {
        this.heroSelectionRepository = heroSelectionRepository;
        this.heroSelectionFiller = heroSelectionFiller;
    }

    @Override
    public void handleOpen(@NotNull Player player, @NotNull Menu menu) {
        HeroSelection heroSelection = this.heroSelectionRepository
                .getByPlayerId(player.getUniqueId())
                .orElseThrow(() -> {
                    LOGGER.error("No hero selection found for player {}", player.getUniqueId());
                    return new IllegalStateException("No hero selection found for player");
                });

        for (HeroSelectionMember member : heroSelection.members()) {
            menu.set(0, member.column(), MenuButton.of(() -> {
                ItemStack itemStack = new ItemStack(Material.PLAYER_HEAD);
                itemStack.editMeta(SkullMeta.class, skullMeta -> {
                    skullMeta.setPlayerProfile(player.getPlayerProfile());
                    skullMeta.customName(text(
                            member.profile().name().displayName(),
                            NamedTextColor.GREEN)
                    );
                    skullMeta.addItemFlags(ItemFlag.values());
                });
                return itemStack;
            }));
        }

        this.heroSelectionFiller.fillHeroes(menu);
    }
}
