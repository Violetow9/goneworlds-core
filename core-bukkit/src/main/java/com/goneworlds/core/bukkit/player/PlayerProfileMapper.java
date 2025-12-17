package com.goneworlds.core.bukkit.player;

import com.goneworlds.core.bukkit.role.Role;
import com.google.inject.Inject;
import org.jetbrains.annotations.NotNull;

import java.util.List;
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

        return new PlayerProfile(
                id,
                name,
                new PlayerProfilePunishments(List.of()),
                new PlayerProfileRole(Role.PLAYER)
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
