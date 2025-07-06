package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.heroselection.select.SelectHeroPriority;
import com.goneworlds.proto.lobby.matchmaking.queue.heroselection.LeaderJoinMessage;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 1/20/25
 */

public class HeroSelectionLeaderJoinMapper {

    public @NotNull HeroSelection fromProto(@NotNull LeaderJoinMessage proto) {
        UUID playerId = UUID.fromString(proto.getPlayerId());
        return new HeroSelection(playerId, fromProto(proto.getQueueEntry()));
    }

    private @NotNull HeroSelectionQueueEntry fromProto(@NotNull LeaderJoinMessage.QueueEntry proto) {
        UUID leaderId = UUID.fromString(proto.getLeaderId());
        List<LeaderJoinMessage.QueueEntry.Member> protoMembers = proto.getMembersList();
        int groupSize = protoMembers.size();

        List<Integer> columns = determineColumns(groupSize);

        List<LeaderJoinMessage.QueueEntry.Member> orderedMembers = new ArrayList<>(groupSize);
        protoMembers.stream()
                .filter(m -> m.getId().equals(proto.getLeaderId()))
                .findFirst()
                .ifPresent(orderedMembers::add);
        protoMembers.stream()
                .filter(m -> !m.getId().equals(proto.getLeaderId()))
                .forEach(orderedMembers::add);

        List<HeroSelectionQueueEntryMember> members = new ArrayList<>(groupSize);
        for (int i = 0; i < orderedMembers.size(); i++) {
            LeaderJoinMessage.QueueEntry.Member protoMember = orderedMembers.get(i);
            UUID memberId = UUID.fromString(protoMember.getId());
            String name = protoMember.getName();
            int column = columns.get(i);

            members.add(new HeroSelectionQueueEntryMember(
                    memberId,
                    name,
                    column,
                    new EnumMap<>(SelectHeroPriority.class)
            ));
        }

        return new HeroSelectionQueueEntry(leaderId, members);
    }

    private @NotNull List<Integer> determineColumns(int groupSize) {
        return switch (groupSize) {
            case 1 -> Collections.singletonList(4);
            case 2 -> Arrays.asList(3, 5);
            case 3 -> Arrays.asList(2, 4, 6);
            default -> throw new IllegalArgumentException(
                    "Unsupported number of group members: " + groupSize
            );
        };
    }
}
