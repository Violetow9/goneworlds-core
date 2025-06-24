package com.goneworlds.core.daemon.phase.waiting.teleportation;

/**
 * Created by Violetow9 on 4/29/25
 */

public interface WaitingTeleportation {
    boolean isSuccessful();

    boolean isFailed();

    boolean isOngoing();
}
