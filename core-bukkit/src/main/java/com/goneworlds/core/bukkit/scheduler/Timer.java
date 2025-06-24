package com.goneworlds.core.bukkit.scheduler;

/**
 * Created by Violetow9 on 14/07/2024
 */

public interface Timer extends RepeatingTask {
    void start();

    void stop();
}
