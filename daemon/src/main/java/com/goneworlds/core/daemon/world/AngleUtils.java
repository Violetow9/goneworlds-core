package com.goneworlds.core.daemon.world;

import lombok.experimental.UtilityClass;
import org.bukkit.block.BlockFace;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.Map;

/**
 * Created by Violetow9 on 02/09/2024
 */

@UtilityClass
public class AngleUtils {
    private static final Map<BlockFace, Integer> NOTCHES = new EnumMap<>(BlockFace.class);

    static {
        BlockFace[] radials = {
                BlockFace.WEST,
                BlockFace.NORTH_WEST,
                BlockFace.NORTH,
                BlockFace.NORTH_EAST,
                BlockFace.EAST,
                BlockFace.SOUTH_EAST,
                BlockFace.SOUTH,
                BlockFace.SOUTH_WEST
        };

        for (int i = 0; i < radials.length; i++) {
            NOTCHES.put(radials[i], i);
        }
    }

    public static int faceToYaw(@NotNull BlockFace face) {
        return wrapAngle(45 * NOTCHES.getOrDefault(face, 0));
    }

    private static int wrapAngle(int angle) {
        int wrappedAngle = angle;

        while (wrappedAngle <= -180) {
            wrappedAngle += 360;
        }

        while (wrappedAngle > 180) {
            wrappedAngle -= 360;
        }

        return wrappedAngle;
    }

}
