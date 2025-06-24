package com.goneworlds.core.daemon.world;

import com.google.common.base.Preconditions;
import org.bukkit.Bukkit;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * Created by Violetow9 on 20/08/2024
 */

public class WorldCuboid {
    private final String worldName;
    private final int x1;
    private final int y1;
    private final int z1;
    private final int x2;
    private final int y2;
    private final int z2;

    public WorldCuboid(
            @NotNull String worldName,
            @NotNull WorldPosition firstPosition,
            @NotNull WorldPosition secondPosition
    ) {
        Preconditions.checkNotNull(worldName);
        Preconditions.checkNotNull(firstPosition);
        Preconditions.checkNotNull(secondPosition);

        this.worldName = worldName;
        this.x1 = Math.min(firstPosition.x(), secondPosition.x());
        this.y1 = Math.min(firstPosition.y(), secondPosition.y());
        this.z1 = Math.min(firstPosition.z(), secondPosition.z());
        this.x2 = Math.max(firstPosition.x(), secondPosition.x());
        this.y2 = Math.max(firstPosition.y(), secondPosition.y());
        this.z2 = Math.max(firstPosition.z(), secondPosition.z());
    }

    public @NotNull WorldPosition getLowerNE() {
        return new WorldPosition(this.x1, this.y1, this.z1);
    }

    public @NotNull WorldPosition getUpperSW() {
        return new WorldPosition(this.x2, this.y2, this.z2);
    }

    public @NotNull List<Block> getBlocks() {
        Iterator<Block> blockIterator = this.iterator();
        List<Block> copy = new ArrayList<>();
        while (blockIterator.hasNext()) {
            copy.add(blockIterator.next());
        }
        return copy;
    }

    public @NotNull WorldPosition getCenter() {
        int newX1 = this.getUpperX() + 1;
        int newY1 = this.getUpperY() + 1;
        int newZ1 = this.getUpperZ() + 1;
        int centerX = this.getLowerX() + (newX1 - this.getLowerX()) / 2;
        int centerY = this.getLowerY() + (newY1 - this.getLowerY()) / 2;
        int centerZ = this.getLowerZ() + (newZ1 - this.getLowerZ()) / 2;
        return new WorldPosition(centerX, centerY, centerZ);
    }

    public int getSizeX() {
        return (this.x2 - this.x1) + 1;
    }

    public int getSizeY() {
        return (this.y2 - this.y1) + 1;
    }

    public int getSizeZ() {
        return (this.z2 - this.z1) + 1;
    }

    public int getLowerX() {
        return this.x1;
    }

    public int getLowerY() {
        return this.y1;
    }

    public int getLowerZ() {
        return this.z1;
    }

    public int getUpperX() {
        return this.x2;
    }

    public int getUpperY() {
        return this.y2;
    }

    public int getUpperZ() {
        return this.z2;
    }

    public boolean contains(int x, int y, int z) {
        return x >= this.x1 && x <= this.x2 && y >= this.y1 && y <= this.y2 && z >= this.z1 && z <= this.z2;
    }

    public boolean contains(double x, double y, double z) {
        return x >= this.x1 && x <= this.x2 && y >= this.y1 && y <= this.y2 && z >= this.z1 && z <= this.z2;
    }

    public boolean contains(@NotNull WorldPosition position) {
        return this.contains(position.x(), position.y(), position.z());
    }

    public byte getAverageLightLevel() {
        long total = 0;
        int n = 0;
        for (Block b : getBlocks()) {
            if (b.isEmpty()) {
                total += b.getLightLevel();
                ++n;
            }
        }
        return n > 0 ? (byte) (total / n) : 0;
    }

    public @NotNull Iterator<Block> iterator() {
        World world = Bukkit.getWorld(this.worldName);
        if (world == null) {
            throw new IllegalStateException("World " + this.worldName + " is not loaded");
        }

        return new CuboidIterator(world, this.x1, this.y1, this.z1, this.x2, this.y2, this.z2);
    }

    @Override
    public String toString() {
        return "Cuboid: " + this.worldName + "," + this.x1 + "," + this.y1 + "," + this.z1 + "=>" + this.x2 + "," + this.y2 + "," + this.z2;
    }

    public static class CuboidIterator implements Iterator<Block> {
        private final World w;
        private final int baseX;
        private final int baseY;
        private final int baseZ;
        private final int sizeX;
        private final int sizeY;
        private final int sizeZ;
        private int x;
        private int y;
        private int z;

        public CuboidIterator(@NotNull World w, int x1, int y1, int z1, int x2, int y2, int z2) {
            this.w = w;
            this.baseX = x1;
            this.baseY = y1;
            this.baseZ = z1;
            this.sizeX = Math.abs(x2 - x1) + 1;
            this.sizeY = Math.abs(y2 - y1) + 1;
            this.sizeZ = Math.abs(z2 - z1) + 1;
            this.x = this.y = this.z = 0;
        }

        public boolean hasNext() {
            return this.x < this.sizeX && this.y < this.sizeY && this.z < this.sizeZ;
        }

        public @NotNull Block next() {
            Block b = this.w.getBlockAt(this.baseX + this.x, this.baseY + this.y, this.baseZ + this.z);
            if (++x >= this.sizeX) {
                this.x = 0;
                if (++this.y >= this.sizeY) {
                    this.y = 0;
                    ++this.z;
                }
            }
            return b;
        }
    }
}
