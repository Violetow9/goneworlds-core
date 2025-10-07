package com.goneworlds.core.bukkit.translation;

import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * Created by Violetow9 (Paquito) on 01/03/2024
 */

public record TranslatableArgument(@NotNull String key, @NotNull String value) {

    @Override
    public String toString() {
        return "MessageArgument{" +
                "key='" + key + '\'' +
                ", value='" + value + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof TranslatableArgument(String key1, String value1))) return false;
        return Objects.equals(key, key1) && Objects.equals(value, value1);
    }

    @Override
    public int hashCode() {
        return Objects.hash(key, value);
    }
}
