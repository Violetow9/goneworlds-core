package com.goneworlds.core.bukkit.group.invite;

import com.goneworlds.core.bukkit.group.Group;
import org.jetbrains.annotations.Nullable;

/**
 * Created by Violetow9 on 9/16/25
 */

public record GroupInviteResult(
        @Nullable Group group,
        @Nullable GroupInviteError error
) {
}
