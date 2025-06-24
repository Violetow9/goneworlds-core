package com.goneworlds.core.common.translation;

import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 10/06/2024
 */

public class FakeTranslationRepository implements TranslationRepository {

    @Override
    public @NotNull CompletableFuture<Map<String, Map<Language, String>>> translations() {
        return CompletableFuture.supplyAsync(() -> Map.of(
                "hello", Map.of(
                        Language.ENGLISH, "Hello",
                        Language.SPANISH, "Hola"
                ),
                "goodbye", Map.of(
                        Language.ENGLISH, "Goodbye",
                        Language.SPANISH, "Adiós"
                )
        ));
    }
}
