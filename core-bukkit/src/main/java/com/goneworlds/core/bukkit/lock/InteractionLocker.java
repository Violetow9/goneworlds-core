package com.goneworlds.core.bukkit.lock;

import org.bukkit.entity.Player;

/**
 * Created by Violetow9 on 05/12/2025
 */

public interface InteractionLocker {
    boolean tryLock(Player player);

    void unlock(Player player);
    
    boolean isLocked(Player player);
}
