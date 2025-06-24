package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.proto.astraeus.group.ChatResponse;
import org.jetbrains.annotations.NotNull;

/**
 * Created by Violetow9 on 1/14/25
 */

public class GroupChatResultMapper {

    public @NotNull GroupChatResult fromProto(@NotNull ChatResponse.ResponseCase responseCase) {
        return switch (responseCase) {
            case SUCCESS -> GroupChatResult.SUCCESS;
            case NOT_IN_GROUP -> GroupChatResult.NOT_IN_GROUP;
            case RESPONSE_NOT_SET -> throw new IllegalStateException("Response not set");
        };
    }
}
