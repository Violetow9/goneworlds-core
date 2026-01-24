package com.goneworlds.core.daemon.world;

import org.jetbrains.annotations.NotNull;

public record WorldBounds(double minX, double minZ, double maxX, double maxZ) {

    public static @NotNull WorldBounds of(@NotNull WorldPosition pos1, @NotNull WorldPosition pos2) {
        double minX = Math.min(pos1.x(), pos2.x());
        double minZ = Math.min(pos1.z(), pos2.z());
        double maxX = Math.max(pos1.x(), pos2.x());
        double maxZ = Math.max(pos1.z(), pos2.z());
        return new WorldBounds(minX, minZ, maxX, maxZ);
    }

    public @NotNull WorldPosition getCenter() {
        double centerX = (minX + maxX) / 2.0;
        double centerZ = (minZ + maxZ) / 2.0;
        return new WorldPosition((int) centerX, 0, (int) centerZ);
    }

    public @NotNull WorldPosition getTopCorner() {
        return new WorldPosition((int) minX, 0, (int) minZ);
    }

    public @NotNull WorldPosition getBottomCorner() {
        return new WorldPosition((int) maxX, 0, (int) maxZ);
    }

    public double maxDistanceFrom(double x, double z) {
        double toWest = x - minX;
        double toEast = maxX - x;
        double toNorth = z - minZ;
        double toSouth = maxZ - z;

        return Math.max(Math.max(toWest, toEast), Math.max(toNorth, toSouth));
    }
}
