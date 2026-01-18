package com.goneworlds.core.bukkit.translation;

import com.google.inject.Singleton;
import lombok.RequiredArgsConstructor;
import org.jetbrains.annotations.NotNull;

import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 03/03/2024
 */

@RequiredArgsConstructor
@Singleton
public class ArgumentApplier {
    private final String argumentDelimiter;

    public @NotNull String applyArguments(
            @NotNull String message,
            @NotNull TranslatableArguments arguments
    ) {
        for (TranslatableArgument argument : arguments.arguments()) {
            message = message.replace(argumentDelimiter + argument.key() + argumentDelimiter, argument.value());
        }
        return message;
    }

    public @NotNull String applyArgument(
            @NotNull String message,
            @NotNull String argument,
            @NotNull String value
    ) {
        return message.replace(
                argumentDelimiter + argument + argumentDelimiter,
                value
        );
    }

    public @NotNull String applyArguments(
            @NotNull String message,
            @NotNull Map<String, String> arguments
    ) {
        for (Map.Entry<String, String> entry : arguments.entrySet()) {
            message = applyArgument(message, entry.getKey(), entry.getValue());
        }
        return message;
    }
}
