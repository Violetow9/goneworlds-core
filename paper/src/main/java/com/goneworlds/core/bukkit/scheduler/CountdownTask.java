package com.goneworlds.core.bukkit.scheduler;

/**
 * Created by Violetow9 on 14/07/2024
 */

public interface CountdownTask {
    void onTick(int tick);

    void complete();
}
