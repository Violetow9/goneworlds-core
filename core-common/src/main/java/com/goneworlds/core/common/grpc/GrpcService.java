package com.goneworlds.core.common.grpc;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Supplier;

/**
 * Created by Violetow9 on 15/01/2025
 */

public class GrpcService {
    private final ThreadPoolExecutor threadPoolExecutor;

    @Inject
    public GrpcService(@GrpcBinding ThreadPoolExecutor threadPoolExecutor) {
        this.threadPoolExecutor = threadPoolExecutor;
    }

    public @NotNull CompletableFuture<Void> run(@NotNull Runnable runnable) {
        return CompletableFuture.runAsync(runnable, this.threadPoolExecutor);
    }

    public @NotNull <T> CompletableFuture<T> run(@NotNull Supplier<T> supplier) {
        return CompletableFuture.supplyAsync(supplier, this.threadPoolExecutor);
    }
}
