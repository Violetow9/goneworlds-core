package com.goneworlds.core.common.translation;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 31/05/2024
 */

public record Translatable(
        @NotNull String messageKey,
        @NotNull TranslatableArguments arguments
) {
    
    private static final Translatable EMPTY = new Translatable("", TranslatableArguments.empty());

    public static @NotNull Translatable empty() {
        return EMPTY;
    }

    public static @NotNull Translatable of(@NotNull String messageKey, @NotNull TranslatableArguments arguments) {
        return new Translatable(messageKey, arguments);
    }

    public static @NotNull Translatable of(@NotNull String messageKey) {
        return new Translatable(messageKey, TranslatableArguments.empty());
    }

    public static @NotNull Translatable of(@NotNull String messageKey, @NotNull TranslatableArgument... arguments) {
        return new Translatable(messageKey, TranslatableArguments.of(arguments));
    }
}
