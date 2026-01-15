package com.goneworlds.core.bukkit.translation;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

@Singleton
public class InMemoryTranslationRepository implements TranslationRepository {
    private final Map<String, Map<Language, String>> translations = new HashMap<>();

    @Override
    public @NotNull CompletableFuture<Map<String, Map<Language, String>>> translations() {
        return CompletableFuture.supplyAsync(() -> this.translations);
    }
}
