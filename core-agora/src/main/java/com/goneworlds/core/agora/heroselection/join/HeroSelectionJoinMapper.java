package com.goneworlds.core.agora.heroselection.join;

import com.goneworlds.core.agora.heroselection.HeroSelection;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntry;
import com.goneworlds.core.agora.heroselection.HeroSelectionQueueEntryMember;
import com.goneworlds.core.agora.heroselection.select.SelectHeroPriority;
import com.goneworlds.proto.astraeus.matchmaking.lobby.heroselection.JoinResponse;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.UUID;

/**
 * Created by Violetow9 on 7/1/25
 */

public class HeroSelectionJoinMapper {

    public @NotNull HeroSelection fromProto(
            @NotNull UUID playerId,
            @NotNull JoinResponse.Joined joined
    ) {
        return new HeroSelection(
                playerId,
                new HeroSelectionQueueEntry(
                        UUID.fromString(joined.getLeaderId()),
                        joined.getMembersList().stream()
                                .map(this::fromProto)
                                .toList()
                )
        );
    }

    private @NotNull HeroSelectionQueueEntryMember fromProto(
            @NotNull JoinResponse.Joined.Member member
    ) {
        return new HeroSelectionQueueEntryMember(
                UUID.fromString(member.getId()),
                member.getName(),
                0,
                new EnumMap<>(SelectHeroPriority.class)
        );
    }
}