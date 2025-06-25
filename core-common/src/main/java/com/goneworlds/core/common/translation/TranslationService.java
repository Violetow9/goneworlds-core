package com.goneworlds.core.common.translation;

import com.google.inject.Inject;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 31/05/2024
 */

public class TranslationService {
    private final TranslationCache translationCache;
    private final Translator translator;

    @Inject
    public TranslationService(
            TranslationCache translationCache,
            Translator translator
    ) {
        this.translationCache = translationCache;
        this.translator = translator;
    }

    public @NotNull Component translateComponent(
            @NotNull Translatable translatable,
            @NotNull Language language
    ) {
        return MiniMessage.miniMessage().deserialize(
                this.translate(translatable, language)
        );
    }

    public @NotNull String translate(
            @NotNull Translatable translatable,
            @NotNull Language language
    ) {
        Map<Language, String> translations = this.translationCache
                .translations(translatable.messageKey())
                .orElse(null);
        if (translations == null) {
            return translatable.messageKey();
        }

        return this.translator.translate(
                translations,
                translatable.arguments(),
                language
        );
    }
}
