package com.goneworlds.core.bukkit.group.chat;

import com.goneworlds.proto.astraeus.group.ChatRequest;
import com.goneworlds.proto.astraeus.group.ChatResponse;
import com.goneworlds.proto.astraeus.group.GroupServiceGrpc;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 1/14/25
 */

public class AstraeusGroupChatStrategy implements GroupChatStrategy {
    private final GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub;
    private final GroupChatResultMapper groupChatResultMapper;

    @Inject
    public AstraeusGroupChatStrategy(GroupServiceGrpc.GroupServiceBlockingStub groupServiceBlockingStub,
                                     GroupChatResultMapper groupChatResultMapper) {
        this.groupServiceBlockingStub = groupServiceBlockingStub;
        this.groupChatResultMapper = groupChatResultMapper;
    }

    @Override
    public @NotNull GroupChatResult playerChat(@NotNull UUID senderId, @NotNull String message) {
        ChatRequest request = ChatRequest.newBuilder()
                .setSenderId(senderId.toString())
                .setMessage(message)
                .build();
        ChatResponse response = this.groupServiceBlockingStub.chat(request);
        return this.groupChatResultMapper.fromProto(response.getResponseCase());
    }
}
