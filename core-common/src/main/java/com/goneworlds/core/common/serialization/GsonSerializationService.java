package com.goneworlds.core.common.serialization;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.io.Reader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/**
 * Created by Violetow9 (Paquito) on 10/2/23
 */

@Singleton
public class GsonSerializationService {
    private static final Charset BYTES_CHARSET = StandardCharsets.UTF_8;

    private GsonBuilder gsonBuilder;
    private Gson gson;

    @Inject
    public GsonSerializationService() {
        this.gsonBuilder = new GsonBuilder().setPrettyPrinting();
        this.gson = this.gsonBuilder.create();
    }

    public void registerSerializer(@NotNull GsonSerializer serializer) {
        this.gsonBuilder = this.gsonBuilder.registerTypeAdapter(serializer.getType(), serializer);
        this.gson = this.gsonBuilder.create();
    }

    public <T> byte[] toBytes(T object) {
        return this.gson.toJson(object).getBytes(BYTES_CHARSET);
    }

    public <T> byte[] toBytes(T object, Class<T> clazz) {
        return this.gson.toJson(object, clazz).getBytes(BYTES_CHARSET);
    }

    public <T> String toString(T object) {
        return this.gson.toJson(object);
    }

    public <T> String toString(T object, Class<T> clazz) {
        return this.gson.toJson(object, clazz);
    }

    public <T> T fromBytes(byte[] bytes, Class<T> clazz) {
        return this.gson.fromJson(new String(bytes, BYTES_CHARSET), clazz);
    }

    public <T> T fromString(String string, Class<T> clazz) {
        return this.gson.fromJson(string, clazz);
    }

    public <T> T fromReader(Reader reader, Class<T> clazz) {
        return this.gson.fromJson(reader, clazz);
    }
}
