package com.goneworlds.core.agora.hero.selection.join;

import com.goneworlds.core.agora.hero.selection.HeroSelection;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.hero.selection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.hero.selection.select.SelectHeroPriority;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.LeaderJoinMessage;
import org.jetbrains.annotations.NotNull;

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
        List<HeroSelectionQueueEntryMember> members = proto.getMembersList().stream().map(this::fromProto).toList();
        return new HeroSelectionQueueEntry(leaderId, members);
    }

    private @NotNull HeroSelectionQueueEntryMember fromProto(@NotNull LeaderJoinMessage.QueueEntry.Member proto) {
        UUID memberId = UUID.fromString(proto.getId());
        return new HeroSelectionQueueEntryMember(
                memberId,
                proto.getName(),
                orderToColumn(proto.getOrder()),
                new EnumMap<>(SelectHeroPriority.class)
        );
    }

    private int orderToColumn(int order) {
        return switch (order) {
            case 1 -> 2;
            case 2 -> 4;
            case 3 -> 6;
            default -> throw new IllegalArgumentException("Invalid order: " + order);
        };
    }
}
