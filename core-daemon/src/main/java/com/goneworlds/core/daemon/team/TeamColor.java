package com.goneworlds.core.daemon.team;

import com.goneworlds.proto.game.CreationTeam;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextColor;
import org.bukkit.Material;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;

/**
 * Created by Violetow9 on 06/06/2024
 */

public record TeamColor(
        @NotNull String name,
        @NotNull NamedTextColor textColor,
        @NotNull Material woolMaterial
) {

    public static @NotNull TeamColor fromCreation(CreationTeam.TeamColor creationColor) {
        return new TeamColor(
                creationColor.getName(),
                Objects.requireNonNull(
                        NamedTextColor.nearestTo(
                                Objects.requireNonNull(TextColor.fromHexString(creationColor.getHex()))
                        )),
                Objects.requireNonNull(Material.matchMaterial(creationColor.getMaterial())));
    }
}
