package com.goneworlds.core.daemon.phase.starting.countdown;

/**
 * Created by Violetow9 on 5/6/25
 */

public interface StartingCountdownHandler {
    void onTick(int ticks);

    void onComplete();
}
