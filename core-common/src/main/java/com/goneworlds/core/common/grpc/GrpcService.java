package com.goneworlds.core.common.grpc;

import com.google.inject.Inject;
import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.function.Supplier;

/**
 * Created by Violetow9 on 15/01/2025
 */

@Singleton
public class GrpcService {
    private final ExecutorService executorService;

    @Inject
    public GrpcService(@GrpcBinding ExecutorService executorService) {
        this.executorService = executorService;
    }

    public @NotNull CompletableFuture<Void> run(@NotNull Runnable runnable) {
        return CompletableFuture.runAsync(runnable, this.executorService);
    }

    public @NotNull <T> CompletableFuture<T> run(@NotNull Supplier<T> supplier) {
        return CompletableFuture.supplyAsync(supplier, this.executorService);
    }
}
