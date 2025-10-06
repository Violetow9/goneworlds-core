package com.goneworlds.agora.heroselection.join;

import com.goneworlds.agora.heroselection.HeroSelection;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.agora.heroselection.select.SelectPriority;
import com.goneworlds.proto.lobby.HeroSelectionLeaderJoinedEvent;
import org.jetbrains.annotations.NotNull;

import java.util.*;

/**
 * Created by Violetow9 on 1/20/25
 */

public class LeaderJoinMapper {

    public @NotNull HeroSelection fromProto(@NotNull HeroSelectionLeaderJoinedEvent proto) {
        UUID playerId = UUID.fromString(proto.getPlayerId());
        return new HeroSelection(playerId, fromProto(proto.getQueueEntry()));
    }

    private @NotNull HeroSelectionQueueEntry fromProto(@NotNull HeroSelectionLeaderJoinedEvent.QueueEntry proto) {
        UUID leaderId = UUID.fromString(proto.getLeaderId());
        List<HeroSelectionLeaderJoinedEvent.QueueEntry.Member> protoMembers = proto.getMembersList();
        int groupSize = protoMembers.size();

        List<Integer> columns = determineColumns(groupSize);

        List<HeroSelectionLeaderJoinedEvent.QueueEntry.Member> orderedMembers = new ArrayList<>(groupSize);
        protoMembers.stream()
                .filter(m -> m.getId().equals(proto.getLeaderId()))
                .findFirst()
                .ifPresent(orderedMembers::add);
        protoMembers.stream()
                .filter(m -> !m.getId().equals(proto.getLeaderId()))
                .forEach(orderedMembers::add);

        List<HeroSelectionQueueEntryMember> members = new ArrayList<>(groupSize);
        for (int i = 0; i < orderedMembers.size(); i++) {
            HeroSelectionLeaderJoinedEvent.QueueEntry.Member protoMember = orderedMembers.get(i);
            UUID memberId = UUID.fromString(protoMember.getId());
            String name = protoMember.getName();
            int column = columns.get(i);

            members.add(new HeroSelectionQueueEntryMember(
                    memberId,
                    name,
                    column,
                    new EnumMap<>(SelectPriority.class)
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
