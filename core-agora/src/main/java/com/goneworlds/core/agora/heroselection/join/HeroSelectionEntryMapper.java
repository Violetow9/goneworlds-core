package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.heroselection.select.SelectHeroPriority;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.LeaderJoinMessage;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 1/20/25
 */

public class HeroSelectionEntryMapper {

    public @NotNull HeroSelection fromProto(@NotNull LeaderJoinMessage proto) {
        UUID playerId = UUID.fromString(proto.getPlayerId());
        return new HeroSelection(playerId, fromProto(proto.getQueueEntry()));
    }

    private @NotNull HeroSelectionQueueEntry fromProto(@NotNull LeaderJoinMessage.QueueEntry proto) {
        UUID leaderId = UUID.fromString(proto.getLeaderId());

        int column = 2;
        List<HeroSelectionQueueEntryMember> members = new ArrayList<>();
        for (LeaderJoinMessage.QueueEntry.Member protoMember : proto.getMembersList()) {
            UUID memberId = UUID.fromString(protoMember.getId());
            boolean isLeader = memberId.equals(leaderId);

            int finalColumn = column;

            if (isLeader) {
                finalColumn = 4;
            } else {
                if (column == 2) {
                    column = 6;
                }
            }

            members.add(new HeroSelectionQueueEntryMember(
                    memberId,
                    protoMember.getName(),
                    finalColumn,
                    new EnumMap<>(SelectHeroPriority.class)
            ));
        }
        return new HeroSelectionQueueEntry(leaderId, members);
    }
}
