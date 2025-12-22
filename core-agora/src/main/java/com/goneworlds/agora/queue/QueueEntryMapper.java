package com.goneworlds.agora.queue;

import com.google.inject.Singleton;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 21/12/2025
 */

@Singleton
public class QueueEntryMapper {

    public @NotNull QueueEntry fromProto(@NotNull com.goneworlds.proto.queue.QueueEntry proto) {
        QueueEntry.Member leader = fromProtoMember(proto.getLeader());
        List<QueueEntry.Member> members = proto.getMembersList().stream()
                .map(this::fromProtoMember)
                .toList();
        return new QueueEntry(leader, members);
    }

    private @NotNull QueueEntry.Member fromProtoMember(@NotNull com.goneworlds.proto.queue.QueueEntry.Member proto) {
        return new QueueEntry.Member(
                UUID.fromString(proto.getId()),
                proto.getName()
        );
    }
}
