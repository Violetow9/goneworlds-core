package com.goneworlds.core.common.rabbitmq.consumer;

import org.jetbrains.annotations.NotNull;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Objects;

/**
 * Created by Violetow9 (Paquito) on 10/04/2024
 */

public record IncomingMessage(
        @NotNull String appId,
        @NotNull String type,
        byte[] body
) {
    
    public static IncomingMessage of(@NotNull String appId, @NotNull String type, byte[] body) {
        return new IncomingMessage(appId, type, body);
    }

    public static IncomingMessage of(@NotNull String appId, @NotNull String type, @NotNull String body) {
        return new IncomingMessage(appId, type, body.getBytes(StandardCharsets.UTF_8));
    }

    public @NotNull String bodyAsString() {
        return new String(body, StandardCharsets.UTF_8);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        IncomingMessage that = (IncomingMessage) o;
        return Objects.equals(type, that.type) && Objects.deepEquals(body, that.body) && Objects.equals(appId, that.appId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(appId, type, Arrays.hashCode(body));
    }

    @Override
    public String toString() {
        return "IncomingMessage{" +
                "appId='" + appId + '\'' +
                ", type='" + type + '\'' +
                ", body=" + Arrays.toString(body) +
                '}';
    }
}
