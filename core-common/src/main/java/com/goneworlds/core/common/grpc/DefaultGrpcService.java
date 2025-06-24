package com.goneworlds.core.common.grpc;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.function.Supplier;

/**
 * Created by Violetow9 on 15/01/2025
 */

public class DefaultGrpcService implements GrpcService {
    private final ThreadPoolExecutor threadPoolExecutor;

    @Inject
    public DefaultGrpcService(@GrpcBinding ThreadPoolExecutor threadPoolExecutor) {
        this.threadPoolExecutor = threadPoolExecutor;
    }

    @Override
    public @NotNull CompletableFuture<Void> run(@NotNull Runnable runnable) {
        return CompletableFuture.runAsync(runnable, this.threadPoolExecutor);
    }

    @Override
    public @NotNull <T> CompletableFuture<T> run(@NotNull Supplier<T> supplier) {
        return CompletableFuture.supplyAsync(supplier, this.threadPoolExecutor);
    }
}
