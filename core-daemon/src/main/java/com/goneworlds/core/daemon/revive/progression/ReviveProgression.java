package com.goneworlds.core.daemon.revive.progression;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Created by Violetow9 on 2/5/25
 */

public class ReviveProgression {
    private final AtomicInteger value = new AtomicInteger(0);

    public int get() {
        return this.value.get();
    }

    public int decrementAndGet() {
        return this.value.updateAndGet(current -> Math.max(0, current - 1));
    }

    public int incrementAndGet() {
        return this.value.incrementAndGet();
    }
    
    public void reset() {
        this.value.set(0);
    }
}
