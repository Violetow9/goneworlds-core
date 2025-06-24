package com.goneworlds.core.bukkit.group.leave;

import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public interface GroupLeaveStrategy {
    @NotNull GroupLeaveResult leave(@NotNull UUID senderId);
}
