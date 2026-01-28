package com.goneworlds.core.common.serialization;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 (Paquito) on 10/2/23
 */

public class GsonChain {
    private final JsonObject jsonObject = new JsonObject();

    public @NotNull GsonChain add(@NotNull String key, @NotNull String value) {
        this.jsonObject.addProperty(key, value);
        return this;
    }

    public @NotNull GsonChain add(@NotNull String key, @NotNull Number value) {
        this.jsonObject.addProperty(key, value);
        return this;
    }

    public @NotNull GsonChain add(@NotNull String key, @NotNull Boolean value) {
        this.jsonObject.addProperty(key, value);
        return this;
    }

    public @NotNull GsonChain add(@NotNull String key, @NotNull Character value) {
        this.jsonObject.addProperty(key, value);
        return this;
    }

    public @NotNull GsonChain add(@NotNull String key, @NotNull JsonElement value) {
        this.jsonObject.add(key, value);
        return this;
    }

    public @NotNull JsonObject create() {
        return this.jsonObject;
    }
}
