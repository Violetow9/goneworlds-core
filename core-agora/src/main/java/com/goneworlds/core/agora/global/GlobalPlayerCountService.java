package com.goneworlds.core.agora.global;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by Violetow9 on 11/01/2025
 */

public class GlobalPlayerCountService {
    private final AtomicInteger playerCount = new AtomicInteger(0);

    public int getPlayerCount() {
        return playerCount.get();
    }

    public void setPlayerCount(int playerCount) {
        this.playerCount.set(playerCount);
    }
}
