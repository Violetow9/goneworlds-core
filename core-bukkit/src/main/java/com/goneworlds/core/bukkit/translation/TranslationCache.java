package com.goneworlds.core.bukkit.translation;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Optional;

/**
 * Created by Violetow9 (Paquito) on 07/04/2024
 */

public interface TranslationCache {
    void add(@NotNull String key, @NotNull Map<Language, String> translations);

    @NotNull
    Optional<Map<Language, String>> translations(@NotNull String key);
}
