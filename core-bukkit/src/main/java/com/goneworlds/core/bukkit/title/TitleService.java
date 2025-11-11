package com.goneworlds.core.bukkit.title;

import com.goneworlds.core.bukkit.player.PlayerAdapter;
import com.goneworlds.core.bukkit.translation.Language;
import com.goneworlds.core.bukkit.translation.Translatable;
import com.goneworlds.core.bukkit.translation.TranslationService;
import com.google.common.base.Preconditions;
import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 (Paquito) on 31/05/2024
 */

public class TitleService {
    private final TranslationService translationService;
    private final PlayerAdapter playerAdapter;

    @Inject
    public TitleService(
            TranslationService translationService,
            PlayerAdapter playerAdapter
    ) {
        this.translationService = translationService;
        this.playerAdapter = playerAdapter;
    }

    public void sendTranslatedTitle(
            @NotNull Player player,
            @NotNull Translatable title,
            @NotNull Translatable subtitle,
            @NotNull Title.Times times,
            @NotNull Language language
    ) {
        Preconditions.checkNotNull(player);
        Preconditions.checkArgument(player.isConnected());
        Preconditions.checkNotNull(title);
        Preconditions.checkNotNull(subtitle);
        Preconditions.checkNotNull(times);
        Preconditions.checkNotNull(language);

        Component translatedTitle = this.translationService.translateComponent(title, language);
        Component translatedSubtitle = this.translationService.translateComponent(subtitle, language);
        this.sendTitle(player, Title.title(translatedTitle, translatedSubtitle, times));
    }

    public void sendTranslatedTitle(
            @NotNull UUID playerId,
            @NotNull Translatable title,
            @NotNull Translatable subtitle,
            @NotNull Title.Times times,
            @NotNull Language language
    ) {
        Preconditions.checkNotNull(playerId);
        Preconditions.checkNotNull(title);
        Preconditions.checkNotNull(subtitle);
        Preconditions.checkNotNull(times);
        Preconditions.checkNotNull(language);

        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.sendTranslatedTitle(player, title, subtitle, times, language);
    }

    public void sendTitle(@NotNull Player player, @NotNull Title title) {
        player.showTitle(title);
    }

    public void sendTitle(@NotNull UUID playerId, @NotNull Title title) {
        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.sendTitle(player, title);
    }

    public void resetTitle(@NotNull Player player) {
        player.resetTitle();
    }

    public void resetTitle(@NotNull UUID playerId) {
        Player player = this.playerAdapter.fromUuid(playerId).orElseThrow();
        this.resetTitle(player);
    }
}
