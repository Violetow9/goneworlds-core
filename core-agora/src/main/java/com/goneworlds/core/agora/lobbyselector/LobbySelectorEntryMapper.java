package com.goneworlds.core.agora.lobbyselector;

import com.goneworlds.proto.lobby.selector.AddEntriesMessage;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 10/01/2025
 */

public class LobbySelectorEntryMapper {

    public @NotNull LobbySelectorEntry fromProto(@NotNull AddEntriesMessage.Entry proto) {
        return new LobbySelectorEntry(
                proto.getId(),
                proto.getName(),
                proto.getMaxPlayerCount(),
                proto.getPlayerCount()
        );
    }
}
