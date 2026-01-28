package com.goneworlds.core.bukkit.player;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 11/4/25
 */

public class PlayerProfileNameMapper {

    public @NotNull PlayerProfileName fromProto(@NotNull com.goneworlds.proto.player.PlayerProfileName proto) {
        return new PlayerProfileName(
                proto.getRealName(),
                proto.getDisplayName()
        );
    }
}
