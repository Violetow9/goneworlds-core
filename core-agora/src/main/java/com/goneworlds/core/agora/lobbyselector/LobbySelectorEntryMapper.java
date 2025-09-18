package com.goneworlds.core.agora.lobbyselector;

import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbySelectorEntryMapper {

    public @NotNull LobbySelectorEntry fromProto(@NotNull com.goneworlds.proto.lobby.LobbySelectorEntry proto) {
        return new LobbySelectorEntry(
                proto.getId(),
                proto.getName(),
                proto.getMaxPlayerCount(),
                proto.getPlayerCount()
        );
    }
}
