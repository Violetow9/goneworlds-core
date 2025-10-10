package com.goneworlds.agora.common.global;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by Violetow9 on 18/09/2025
 */

public class GlobalPlayerCounter {
    private final AtomicInteger playerCount = new AtomicInteger(0);

    public int count() {
        return playerCount.get();
    }

    public void update(int playerCount) {
        this.playerCount.set(playerCount);
    }
}
