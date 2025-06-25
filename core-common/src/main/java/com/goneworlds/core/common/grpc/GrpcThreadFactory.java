package com.goneworlds.core.common.grpc;

import org.jetbrains.annotations.NotNull;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by Violetow9 on 15/01/2025
 */

public class GrpcThreadFactory implements ThreadFactory {
    private static final AtomicInteger poolNumber = new AtomicInteger(1);

    private final AtomicInteger threadNumber = new AtomicInteger(1);
    private final String namePrefix;

    public GrpcThreadFactory(@NotNull String baseName) {
        this.namePrefix = baseName + "-pool" + poolNumber.getAndIncrement() + "-thread-";
    }

    @Override
    public Thread newThread(@NotNull Runnable r) {
        Thread thread = new Thread(
                null,
                r,
                this.namePrefix + this.threadNumber.getAndIncrement(),
                0
        );
        thread.setDaemon(true);
        return thread;
    }
}
