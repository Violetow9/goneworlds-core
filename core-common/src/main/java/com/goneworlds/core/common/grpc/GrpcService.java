package com.goneworlds.core.common.grpc;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

/**
 * Created by Violetow9 on 15/01/2025
 */

public interface GrpcService {
    @NotNull CompletableFuture<Void> run(@NotNull Runnable runnable);

    @NotNull <T> CompletableFuture<T> run(@NotNull Supplier<T> supplier);
}
