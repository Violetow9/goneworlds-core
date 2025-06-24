package com.goneworlds.core.hermes.server.playercount;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by Violetow9 on 11/06/2024
 */

public class GlobalPlayerCountService {
    private final AtomicInteger playerCount = new AtomicInteger();
    private final AtomicInteger maximumPlayerCount = new AtomicInteger();

    public void playerCount(int playerCount) {
        this.playerCount.set(playerCount);
    }

    public int playerCount() {
        return this.playerCount.get();
    }

    public int maximumPlayerCount() {
        return this.maximumPlayerCount.get();
    }

    public void maximumPlayerCount(int maximumPlayerCount) {
        this.maximumPlayerCount.set(maximumPlayerCount);
    }
}
