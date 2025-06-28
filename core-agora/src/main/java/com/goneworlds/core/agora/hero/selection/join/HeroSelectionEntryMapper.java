package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.LeaderJoinMessage;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.Map;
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

        Map<UUID, HeroSelectionQueueEntryMember> members = new HashMap<>();
        for (LeaderJoinMessage.QueueEntry.Member protoMember : proto.getMembersList()) {
            UUID memberId = UUID.fromString(protoMember.getId());
            HeroSelectionQueueEntryMember member = new HeroSelectionQueueEntryMember(
                    memberId,
                    protoMember.getName(),
                    protoMember.getOrder(),
                    new HashMap<>()
            );
            members.put(memberId, member);
        }

        return new HeroSelectionQueueEntry(leaderId, members);
    }
}
