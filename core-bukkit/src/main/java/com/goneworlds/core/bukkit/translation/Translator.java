package com.goneworlds.core.bukkit.translation;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.Comparator;
import java.util.Map;

/**
 * Created by Violetow9 on 10/06/2024
 */

@Singleton
public class Translator {
    private final ArgumentApplier argumentApplier;

    @Inject
    public Translator(ArgumentApplier argumentApplier) {
        this.argumentApplier = argumentApplier;
    }

    public @NotNull String translate(
            @NotNull Map<Language, String> translations,
            @NotNull TranslatableArguments arguments,
            @NotNull Language language
    ) {
        String translation = translations.get(language);
        if (translation != null) {
            translation = this.argumentApplier.applyArguments(
                    translation,
                    arguments
            );
            return translation;
        }

        return translations.keySet().stream()
                .sorted(Comparator.comparing(Language::ordinal))
                .filter(translations::containsKey)
                .map(translations::get)
                .findFirst()
                .map(t -> this.argumentApplier.applyArguments(t, arguments))
                .orElse("");
    }
}
