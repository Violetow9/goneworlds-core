package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntryBuilder;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.HeroSelectionJoinResponse;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 7/1/25
 */

public class JoinMapper {

    public @NotNull HeroSelectionQueueEntry fromProto(@NotNull HeroSelectionJoinResponse.Success proto) {
        UUID leaderId = UUID.fromString(proto.getLeaderId());
        List<HeroSelectionJoinResponse.Success.Member> membersList = proto.getMembersList();

        HeroSelectionQueueEntryBuilder queueEntryBuilder = new HeroSelectionQueueEntryBuilder(
                membersList.size(),
                leaderId
        );

        for (HeroSelectionJoinResponse.Success.Member member : membersList) {
            UUID id = UUID.fromString(member.getId());
            String name = member.getName();
            int order = member.getOrder();

            queueEntryBuilder.addMember(id, name, order);
        }

        return queueEntryBuilder.build();
    }
}