package com.goneworlds.core.bukkit.translation;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 10/06/2024
 */

public interface TranslationRepository {
    @NotNull
    CompletableFuture<Map<String, Map<Language, String>>> translations();
}
