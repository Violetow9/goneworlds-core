package com.goneworlds.agora.heroselection;

import com.goneworlds.core.bukkit.player.PlayerProfile;
import com.goneworlds.core.bukkit.player.PlayerProfileMapper;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Created by Violetow9 on 21/11/2025
 */

public class HeroSelectionMapper {
    private final PlayerProfileMapper playerProfileMapper;
    private final HeroSelectionMemberMapper heroSelectionMemberMapper;

    @Inject
    public HeroSelectionMapper(
            PlayerProfileMapper playerProfileMapper,
            HeroSelectionMemberMapper heroSelectionMemberMapper
    ) {
        this.playerProfileMapper = playerProfileMapper;
        this.heroSelectionMemberMapper = heroSelectionMemberMapper;
    }

    public @NotNull HeroSelection fromProto(@NotNull com.goneworlds.proto.heroselection.HeroSelection proto) {
        List<@NotNull HeroSelectionMember> members = proto.getMembersList().stream()
                .map(this.heroSelectionMemberMapper::fromProto)
                .toList();

        PlayerProfile leaderProfile = this.playerProfileMapper.fromProto(proto.getLeader());
        HeroSelectionMember leaderMember = members.stream()
                .filter(heroSelectionMember ->
                        heroSelectionMember.profile().id().equals(leaderProfile.id()))
                .findFirst()
                .orElseThrow();

        return new HeroSelection(leaderMember, members);
    }
}
