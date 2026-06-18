package com.goneworlds.core.daemon.world;

import org.jetbrains.annotations.NotNull;

public record WorldBounds(
        @NotNull WorldPosition min,
        @NotNull WorldPosition max
) {

    public static @NotNull WorldBounds of(@NotNull WorldPosition pos1, @NotNull WorldPosition pos2) {
        double minX = Math.min(pos1.x(), pos2.x());
        double minY = Math.min(pos1.y(), pos2.y());
        double minZ = Math.min(pos1.z(), pos2.z());
        double maxX = Math.max(pos1.x(), pos2.x());
        double maxY = Math.max(pos1.y(), pos2.y());
        double maxZ = Math.max(pos1.z(), pos2.z());
        return new WorldBounds(
                new WorldPosition((int) minX, (int) minY, (int) minZ),
                new WorldPosition((int) maxX, (int) maxY, (int) maxZ)
        );
    }

    public @NotNull WorldPosition getCenter() {
        double centerX = (min.x() + max.x()) / 2.0;
        double centerY = (min.y() + max.y()) / 2.0;
        double centerZ = (min.z() + max.z()) / 2.0;
        return new WorldPosition((int) centerX, (int) centerY, (int) centerZ);
    }

    public double maxDistanceFrom(double x, double z) {
        double toWest = Math.abs(x - min.x());
        double toEast = Math.abs(x - max.x());
        double toNorth = Math.abs(z - min.z());
        double toSouth = Math.abs(z - max.z());
        return Math.max(Math.max(toWest, toEast), Math.max(toNorth, toSouth));
    }
}
