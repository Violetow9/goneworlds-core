package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntryBuilder;
import com.goneworlds.proto.lobby.HeroSelectionLeaderJoinedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 10/7/25
 */

public class LeaderJoinMapper {

    public @NotNull HeroSelectionQueueEntry fromProto(@NotNull HeroSelectionLeaderJoinedEvent.QueueEntry queueEntry) {
        UUID leaderId = UUID.fromString(queueEntry.getLeaderId());

        HeroSelectionQueueEntryBuilder queueEntryBuilder = new HeroSelectionQueueEntryBuilder(
                queueEntry.getMembersCount(),
                leaderId
        );

        for (HeroSelectionLeaderJoinedEvent.QueueEntry.Member member : queueEntry.getMembersList()) {
            UUID memberId = UUID.fromString(member.getId());
            String memberName = member.getName();
            int memberOrder = member.getOrder();

            queueEntryBuilder.addMember(memberId, memberName, memberOrder);
        }

        return queueEntryBuilder.build();
    }
}
