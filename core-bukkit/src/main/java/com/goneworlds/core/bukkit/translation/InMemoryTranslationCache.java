package com.goneworlds.core.bukkit.translation;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 (Paquito) on 07/04/2024
 */

@Singleton
public class InMemoryTranslationCache implements TranslationCache {
    private final Map<String, Map<Language, String>> translations = new HashMap<>();

    @Override
    public void add(@NotNull String key, @NotNull Map<Language, String> translations) {
        this.translations.put(key, translations);
    }

    @Override
    public @NotNull Optional<Map<Language, String>> translations(@NotNull String key) {
        if (this.translations.containsKey(key)) {
            return Optional.of(this.translations.get(key));
        }

        return Optional.empty();
    }
}
