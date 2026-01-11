package com.goneworlds.core.bukkit.player;

import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.UUID;

/**
 * Created by Violetow9 on 11/4/25
 */

public class PlayerProfileMapper {
    private final PlayerProfileNameMapper playerProfileNameMapper;

    @Inject
    public PlayerProfileMapper(PlayerProfileNameMapper playerProfileNameMapper) {
        this.playerProfileNameMapper = playerProfileNameMapper;
    }

    public @NotNull PlayerProfile fromProto(@NotNull com.goneworlds.proto.player.PlayerProfile proto) {
        UUID id = UUID.fromString(proto.getId());
        PlayerProfileName name = this.playerProfileNameMapper.fromProto(proto.getName());
        Role role = Role.fromSlug(proto.getRole()).orElse(Role.PLAYER);
        Rank rank = Rank.fromSlug(proto.getRank()).orElse(Rank.NONE);

        return new PlayerProfile(
                id,
                name,
                role,
                rank
        );
    }

    public @NotNull com.goneworlds.proto.player.PlayerProfile toProto(@NotNull PlayerProfile profile) {
        com.goneworlds.proto.player.PlayerProfile.Builder builder = com.goneworlds.proto.player.PlayerProfile.newBuilder();

        builder.setId(profile.id().toString());
        builder.setName(com.goneworlds.proto.player.PlayerProfileName.newBuilder()
                .setRealName(profile.name().realName())
                .setDisplayName(profile.name().displayName())
                .build()
        );

        return builder.build();
    }
}
