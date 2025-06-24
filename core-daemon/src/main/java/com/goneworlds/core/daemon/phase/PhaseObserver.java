package com.goneworlds.core.daemon.phase;

/**
 * Created by Violetow9 on 6/18/25
 */

public interface PhaseObserver {
    void onStart();

    void onEnd();
}
