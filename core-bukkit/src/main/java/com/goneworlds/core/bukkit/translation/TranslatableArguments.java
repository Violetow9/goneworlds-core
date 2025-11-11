package com.goneworlds.core.bukkit.translation;

import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * Created by Violetow9 (Paquito) on 02/03/2024
 */

public record TranslatableArguments(
        @NotNull List<TranslatableArgument> arguments
) implements Iterable<TranslatableArgument> {

    private static final TranslatableArguments EMPTY = new TranslatableArguments(List.of());

    public static TranslatableArguments of(List<TranslatableArgument> arguments) {
        return new TranslatableArguments(arguments);
    }

    public static TranslatableArguments of(TranslatableArgument... arguments) {
        return new TranslatableArguments(List.of(arguments));
    }

    public static TranslatableArguments of(String key, String value) {
        return new TranslatableArguments(List.of(new TranslatableArgument(key, value)));
    }

    public static TranslatableArguments empty() {
        return EMPTY;
    }

    public Map<String, String> toMap() {
        Map<String, String> map = new HashMap<>();
        for (TranslatableArgument argument : arguments) {
            map.put(argument.key(), argument.value());
        }
        return map;
    }

    @NotNull
    @Override
    public Iterator<TranslatableArgument> iterator() {
        return arguments.iterator();
    }
}
