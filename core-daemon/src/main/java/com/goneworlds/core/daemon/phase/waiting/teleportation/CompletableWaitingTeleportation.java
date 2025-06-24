package com.goneworlds.core.daemon.phase.waiting.teleportation;

import lombok.RequiredArgsConstructor;

import java.util.concurrent.CompletableFuture;

/**
 * Created by Violetow9 on 4/29/25
 */

@RequiredArgsConstructor
public class CompletableWaitingTeleportation implements WaitingTeleportation {
    private final CompletableFuture<Boolean> teleportationFuture;

    @Override
    public boolean isSuccessful() {
        return this.teleportationFuture.state() == CompletableFuture.State.SUCCESS;
    }

    @Override
    public boolean isFailed() {
        return this.teleportationFuture.state() == CompletableFuture.State.FAILED;
    }

    @Override
    public boolean isOngoing() {
        return this.teleportationFuture.state() == CompletableFuture.State.RUNNING;
    }
}
