package com.goneworlds.agora.heroselection;

import com.goneworlds.proto.lobby.HeroSelectionLeaderJoinedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Created by Violetow9 on 9/30/25
 */

public class HeroSelectionQueueEntryMapper {

    public @NotNull HeroSelectionQueueEntry fromProto(@NotNull HeroSelectionLeaderJoinedEvent.QueueEntry proto) {
        UUID leaderId = UUID.fromString(proto.getLeaderId());

        List<HeroSelectionQueueEntryMember> members = new ArrayList<>();

        int column = 0;
        for (HeroSelectionLeaderJoinedEvent.QueueEntry.Member protoMember : proto.getMembersList()) {
            UUID playerId = UUID.fromString(protoMember.getId());
            String playerName = protoMember.getName();

            HeroSelectionQueueEntryMember member = new HeroSelectionQueueEntryMember(
                    playerId,
                    playerName,

            )

        }

        proto.getMembersList().stream().map(member -> {
            UUID playerId = UUID.fromString(member.getPlayerId());
            String playerName = member.getPlayerName();
            return new HeroSelectionQueueEntryMember(playerId, playerName,
                    member.get);
        })
    }
}
