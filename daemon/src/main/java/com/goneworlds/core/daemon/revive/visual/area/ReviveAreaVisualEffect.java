// ==================== ReviveAreaVisualEffect.java ====================
package com.goneworlds.core.daemon.revive.visual.area;

import com.goneworlds.core.daemon.revive.area.ReviveArea;
import com.goneworlds.core.daemon.world.WorldBounds;
import com.goneworlds.core.daemon.world.WorldPosition;
import com.goneworlds.core.daemon.world.WorldService;
import com.goneworlds.core.daemon.world.WorldType;
import org.bukkit.*;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

public class ReviveAreaVisualEffect {

    private final Plugin plugin;
    private final ReviveArea area;
    private final WorldService worldService;
    private final ReviveAreaVisualConfig config;

    // Cached bounds values
    private final WorldBounds bounds;
    private final double minX, minY, minZ;
    private final double maxX, maxY, maxZ;
    private final double centerX, centerY, centerZ;
    private final double width, height, depth;
    private final AtomicReference<VisualState> state = new AtomicReference<>(VisualState.IDLE);
    private final AtomicReference<Float> progress = new AtomicReference<>(0f);
    private final AtomicBoolean hasPlayersInside = new AtomicBoolean(false);
    private BukkitTask renderTask;
    // Animation state
    private float animationTick = 0f;
    private float pulsePhase = 0f;
    private float spiralAngle = 0f;
    private float lastSoundProgress = 0f;

    public ReviveAreaVisualEffect(
            @NotNull Plugin plugin,
            @NotNull ReviveArea area,
            @NotNull WorldService worldService,
            @NotNull ReviveAreaVisualConfig config
    ) {
        this.plugin = plugin;
        this.area = area;
        this.worldService = worldService;
        this.config = config;

        // Cache bounds values for performance
        this.bounds = area.bounds();
        this.minX = bounds.min().x();
        this.minY = bounds.min().y();
        this.minZ = bounds.min().z();
        this.maxX = bounds.max().x();
        this.maxY = bounds.max().y();
        this.maxZ = bounds.max().z();

        WorldPosition center = bounds.getCenter();
        this.centerX = center.x();
        this.centerY = center.y();
        this.centerZ = center.z();

        this.width = maxX - minX;
        this.height = maxY - minY;
        this.depth = maxZ - minZ;
    }

    public void start() {
        if (renderTask != null) return;

        this.renderTask = plugin.getServer().getScheduler().runTaskTimer(
                plugin,
                this::render,
                0L,
                config.tickInterval()
        );
    }

    public void stop() {
        if (renderTask != null) {
            renderTask.cancel();
            renderTask = null;
        }
    }

    public void setHasPlayersInside(boolean hasPlayers) {
        this.hasPlayersInside.set(hasPlayers);
    }

    public void setProgress(float value) {
        float clamped = Math.clamp(value, 0f, 1f);
        float previous = progress.getAndSet(clamped);

        if (previous == 0f && clamped > 0f) {
            state.set(VisualState.REVIVING);
            playReviveStartEffect();
        } else if (clamped >= 1f && previous < 1f) {
            state.set(VisualState.COMPLETING);
            playReviveCompleteEffect();
        } else if (clamped == 0f && previous > 0f && previous < 1f) {
            state.set(VisualState.IDLE);
            playReviveCancelEffect();
        }
    }

    public void resetProgress() {
        this.progress.set(0f);
        this.state.set(VisualState.IDLE);
        this.lastSoundProgress = 0f;
    }

    // ========== Render Loop ==========

    private void render() {
        updateAnimationState();

        switch (state.get()) {
            case IDLE -> renderIdleState();
            case REVIVING -> renderRevivingState();
            case COMPLETING -> {
            } // Handled by completion effect
        }
    }

    private void updateAnimationState() {
        animationTick += 0.15f;
        spiralAngle += 0.25f;
        pulsePhase += 0.1f;

        if (animationTick > Math.PI * 2) animationTick = 0f;
        if (spiralAngle > Math.PI * 2) spiralAngle = 0f;
        if (pulsePhase > Math.PI * 2) pulsePhase = 0f;
    }

    // ========== IDLE State ==========

    private void renderIdleState() {
        if (!hasPlayersInside.get()) {
            renderMinimalIdleState();
            return;
        }

        float pulse = (float) (0.7 + 0.3 * Math.sin(pulsePhase));
        Particle.DustOptions pulsedDust = new Particle.DustOptions(config.idleColor(), pulse);

        renderGroundOutline(pulsedDust);
        renderCornerPillars(config.idleColor(), 0.4, pulse);

        if (animationTick < 0.3f) {
            renderAmbientParticles();
        }
    }

    private void renderMinimalIdleState() {
        if (animationTick < 0.5f) {
            Particle.DustOptions dust = new Particle.DustOptions(config.idleColor(), 0.5f);
            renderCornerMarkers(dust);
        }
    }

    // ========== REVIVING State ==========

    private void renderRevivingState() {
        float currentProgress = progress.get();
        double progressY = minY + (height * currentProgress);

        // Base outline
        Particle.DustOptions activeDust = new Particle.DustOptions(config.activeColor(), config.activeParticleSize());
        renderGroundOutline(activeDust);
        renderCeilingOutline(config.activeColor(), 0.6f);

        // Progress ring
        renderProgressRing(progressY, currentProgress);

        // Corner effects
        renderCornerSpirals(currentProgress);
        renderEnergyPillars(currentProgress);

        // Central beam
        renderCentralBeam(currentProgress);

        // Ground runes
        renderGroundRunes(currentProgress);

        // Fill effect
        if (currentProgress > 0.3f) {
            renderFillEffect(currentProgress);
        }

        // Sound checkpoints
        playProgressSound(currentProgress);
    }

    // ========== Render Components ==========

    private void renderGroundOutline(Particle.DustOptions dust) {
        double y = minY + 0.1;
        double spacing = config.particleSpacing();

        for (double x = minX; x <= maxX; x += spacing) {
            spawnDust(x, y, minZ, dust);
            spawnDust(x, y, maxZ, dust);
        }
        for (double z = minZ; z <= maxZ; z += spacing) {
            spawnDust(minX, y, z, dust);
            spawnDust(maxX, y, z, dust);
        }
    }

    private void renderCeilingOutline(Color color, float size) {
        Particle.DustOptions dust = new Particle.DustOptions(color, size);
        double spacing = config.particleSpacing() * 2;

        for (double x = minX; x <= maxX; x += spacing) {
            spawnDust(x, maxY, minZ, dust);
            spawnDust(x, maxY, maxZ, dust);
        }
        for (double z = minZ; z <= maxZ; z += spacing) {
            spawnDust(minX, maxY, z, dust);
            spawnDust(maxX, maxY, z, dust);
        }
    }

    private void renderProgressRing(double y, float progress) {
        float glowSize = 1.2f + 0.3f * (float) Math.sin(animationTick * 2);
        Particle.DustOptions progressDust = new Particle.DustOptions(config.progressColor(), glowSize);

        double spacing = config.particleSpacing() * 0.7;

        for (double x = minX; x <= maxX; x += spacing) {
            spawnDust(x, y, minZ, progressDust);
            spawnDust(x, y, maxZ, progressDust);
        }
        for (double z = minZ; z <= maxZ; z += spacing) {
            spawnDust(minX, y, z, progressDust);
            spawnDust(maxX, y, z, progressDust);
        }

        // Halo effect
        Particle.DustOptions haloDust = new Particle.DustOptions(
                Color.fromRGB(150, 255, 180), 0.5f
        );
        for (double x = minX; x <= maxX; x += spacing * 2) {
            spawnDust(x, y + 0.2, minZ, haloDust);
            spawnDust(x, y - 0.2, maxZ, haloDust);
        }
    }

    private void renderCornerPillars(Color color, double heightRatio, float intensity) {
        Particle.DustOptions dust = new Particle.DustOptions(color, intensity);
        double pillarMaxY = minY + height * heightRatio;

        for (double[] corner : getCorners()) {
            for (double y = minY; y <= pillarMaxY; y += config.particleSpacing() * 2) {
                spawnDust(corner[0], y, corner[1], dust);
            }
        }
    }

    private void renderCornerMarkers(Particle.DustOptions dust) {
        double y = minY + 0.1;
        for (double[] corner : getCorners()) {
            spawnDust(corner[0], y, corner[1], dust);
        }
    }

    private void renderCornerSpirals(float progress) {
        double spiralHeight = height * progress;
        Particle.DustOptions spiralDust = new Particle.DustOptions(
                Color.fromRGB(100, 255, 200), 0.8f
        );

        double[][] corners = getCorners();

        for (int i = 0; i < corners.length; i++) {
            double cornerX = corners[i][0];
            double cornerZ = corners[i][1];

            for (int j = 0; j < 3; j++) {
                float angle = spiralAngle + (float) (j * Math.PI * 2 / 3) + (float) (i * Math.PI / 2);
                double spiralProgress = ((animationTick / (Math.PI * 2)) + (j * 0.33)) % 1.0;

                if (spiralProgress <= progress) {
                    double y = minY + (spiralHeight * spiralProgress);
                    double radius = 0.3 + 0.1 * Math.sin(spiralProgress * Math.PI);
                    double x = cornerX + Math.cos(angle * 3) * radius;
                    double z = cornerZ + Math.sin(angle * 3) * radius;

                    spawnDust(x, y, z, spiralDust);
                }
            }
        }
    }

    private void renderEnergyPillars(float progress) {
        World world = this.worldService.getWorld(WorldType.GAME);
        double pillarMaxY = minY + (height * progress);

        for (double[] corner : getCorners()) {
            for (double y = minY; y <= pillarMaxY; y += config.particleSpacing() * 1.2) {
                float intensity = (float) ((y - minY) / height);
                Color pillarColor = interpolateColor(config.activeColor(), config.progressColor(), intensity);
                Particle.DustOptions dust = new Particle.DustOptions(pillarColor, 0.9f);

                spawnDust(corner[0], y, corner[1], dust);
            }

            // Sparks at top
            if (progress > 0.1f) {
                world.spawnParticle(
                        Particle.ELECTRIC_SPARK,
                        corner[0], pillarMaxY, corner[1],
                        1, 0.1, 0.1, 0.1, 0.02
                );
            }
        }
    }

    private void renderCentralBeam(float progress) {
        if (progress < 0.1f) return;

        World world = this.worldService.getWorld(WorldType.GAME);
        double beamMaxY = minY + (height * progress);

        for (double y = minY; y <= beamMaxY; y += 0.3) {
            world.spawnParticle(
                    Particle.END_ROD,
                    centerX, y, centerZ,
                    1, 0.05, 0.05, 0.05, 0.01
            );
        }

        // Glow orb at top
        world.spawnParticle(
                Particle.GLOW,
                centerX, beamMaxY, centerZ,
                2, 0.1, 0.1, 0.1, 0.01
        );
    }

    private void renderGroundRunes(float progress) {
        double y = minY + 0.05;
        double radius = Math.min(width, depth) * 0.35;
        int runeCount = 6;

        World world = this.worldService.getWorld(WorldType.GAME);

        for (int i = 0; i < runeCount; i++) {
            float runeAngle = (float) (i * Math.PI * 2 / runeCount) + animationTick * 0.3f;
            double x = centerX + Math.cos(runeAngle) * radius;
            double z = centerZ + Math.sin(runeAngle) * radius;

            float runeProgress = (float) i / runeCount;
            if (progress >= runeProgress) {
                Color runeColor = interpolateColor(config.activeColor(), config.progressColor(), progress);
                Particle.DustOptions runeDust = new Particle.DustOptions(runeColor, 1.0f);

                // Rune circle
                for (int j = 0; j < 8; j++) {
                    double smallAngle = j * Math.PI * 2 / 8;
                    double rx = x + Math.cos(smallAngle) * 0.2;
                    double rz = z + Math.sin(smallAngle) * 0.2;
                    spawnDust(rx, y, rz, runeDust);
                }

                // Enchant particles
                world.spawnParticle(
                        Particle.ENCHANT,
                        x, y + 0.5, z,
                        2, 0.1, 0.2, 0.1, 0.5
                );
            } else {
                Particle.DustOptions dimDust = new Particle.DustOptions(config.idleColor(), 0.5f);
                spawnDust(x, y, z, dimDust);
            }
        }
    }

    private void renderFillEffect(float progress) {
        int fillParticles = (int) (progress * 5);

        for (int i = 0; i < fillParticles; i++) {
            double x = minX + Math.random() * width;
            double z = minZ + Math.random() * depth;
            double y = minY + Math.random() * height * progress;

            Particle.DustOptions fillDust = new Particle.DustOptions(
                    Color.fromRGB(150, 255, 180),
                    0.4f + (float) Math.random() * 0.3f
            );
            spawnDust(x, y, z, fillDust);
        }
    }

    private void renderAmbientParticles() {
        double x = minX + Math.random() * width;
        double y = minY + Math.random() * height * 0.5;
        double z = minZ + Math.random() * depth;

        Particle.DustOptions dust = new Particle.DustOptions(config.idleColor(), 0.4f);
        spawnDust(x, y, z, dust);
    }

    // ========== Sound Effects ==========

    private void playProgressSound(float progress) {
        float threshold = (float) (Math.floor(progress * 5) / 5.0);

        World world = this.worldService.getWorld(WorldType.GAME);

        if (threshold > lastSoundProgress && threshold > 0) {
            lastSoundProgress = threshold;
            float pitch = 0.8f + (threshold * 0.4f);

            Location center = getCenterLocation();
            world.playSound(center, Sound.BLOCK_NOTE_BLOCK_CHIME, SoundCategory.PLAYERS, 0.7f, pitch);

            world.spawnParticle(
                    Particle.TOTEM_OF_UNDYING,
                    center.clone().add(0, 1, 0),
                    5, 0.3, 0.3, 0.3, 0.1
            );
        }
    }

    private void playReviveStartEffect() {
        lastSoundProgress = 0f;
        Location center = getCenterLocation();
        World world = this.worldService.getWorld(WorldType.GAME);

        world.playSound(center, Sound.BLOCK_BEACON_ACTIVATE, SoundCategory.PLAYERS, 1.0f, 1.2f);
        world.playSound(center, Sound.BLOCK_ENCHANTMENT_TABLE_USE, SoundCategory.PLAYERS, 0.8f, 0.8f);

        world.spawnParticle(Particle.FLASH, center.clone().add(0, 0.5, 0), 1, 0, 0, 0, 0);
        world.spawnParticle(Particle.END_ROD, center.clone().add(0, 0.5, 0), 30, 0.5, 0.2, 0.5, 0.05);

        // Expanding ring effect
        playExpandingRingEffect(center);
    }

    private void playExpandingRingEffect(Location center) {
        double maxRadius = Math.max(width, depth) / 2;

        final double[] radius = {0};
        final int[] ticks = {0};

        World world = this.worldService.getWorld(WorldType.GAME);

        plugin.getServer().getScheduler().runTaskTimer(plugin, task -> {
            if (ticks[0]++ > 10 || radius[0] > maxRadius) {
                task.cancel();
                return;
            }

            radius[0] += 0.5;
            double y = minY + 0.1;

            for (int i = 0; i < 16; i++) {
                double angle = i * Math.PI * 2 / 16;
                double x = center.getX() + Math.cos(angle) * radius[0];
                double z = center.getZ() + Math.sin(angle) * radius[0];

                if (isInsideBounds(x, z)) {
                    world.spawnParticle(
                            Particle.DUST,
                            x, y, z,
                            1, 0, 0, 0, 0,
                            new Particle.DustOptions(config.progressColor(), 1.0f)
                    );
                }
            }
        }, 0L, 1L);
    }

    private void playReviveCompleteEffect() {
        Location center = getCenterLocation();
        World world = this.worldService.getWorld(WorldType.GAME);

        world.playSound(center, Sound.UI_TOAST_CHALLENGE_COMPLETE, SoundCategory.PLAYERS, 1.0f, 1.0f);
        world.playSound(center, Sound.ENTITY_PLAYER_LEVELUP, SoundCategory.PLAYERS, 1.0f, 1.2f);
        world.playSound(center, Sound.BLOCK_BEACON_POWER_SELECT, SoundCategory.PLAYERS, 1.0f, 1.5f);

        world.spawnParticle(Particle.FLASH, center.clone().add(0, height / 2, 0), 2, 0, 0, 0, 0);
        world.spawnParticle(Particle.TOTEM_OF_UNDYING, center.clone().add(0, 1, 0), 100, 0.5, 0.5, 0.5, 0.3);

        // Ascending spiral
        playAscendingSpiralEffect(center);
    }

    private void playAscendingSpiralEffect(Location center) {
        final double[] spiralHeight = {0};
        final float[] spiralAngle = {0};
        final int[] ticks = {0};

        World world = this.worldService.getWorld(WorldType.GAME);

        plugin.getServer().getScheduler().runTaskTimer(plugin, task -> {
            if (ticks[0]++ > 30) {
                task.cancel();
                state.set(VisualState.IDLE);
                progress.set(0f);
                return;
            }

            spiralHeight[0] += 0.3;
            spiralAngle[0] += 0.5f;

            for (int i = 0; i < 4; i++) {
                double a = spiralAngle[0] + (i * Math.PI / 2);
                double radius = 0.8 - (spiralHeight[0] / height) * 0.5;
                double x = center.getX() + Math.cos(a) * radius;
                double z = center.getZ() + Math.sin(a) * radius;
                double y = minY + spiralHeight[0];

                world.spawnParticle(
                        Particle.DUST,
                        x, y, z,
                        1, 0, 0, 0, 0,
                        new Particle.DustOptions(Color.fromRGB(255, 255, 100), 1.2f)
                );

                world.spawnParticle(Particle.END_ROD, x, y, z, 1, 0.02, 0.02, 0.02, 0.01);
            }

            // Falling golden dust
            if (ticks[0] % 3 == 0) {
                world.spawnParticle(
                        Particle.DUST,
                        centerX + (Math.random() - 0.5) * width,
                        maxY,
                        centerZ + (Math.random() - 0.5) * depth,
                        1, 0, 0, 0, 0,
                        new Particle.DustOptions(Color.fromRGB(255, 215, 0), 1.0f)
                );
            }
        }, 0L, 1L);
    }

    private void playReviveCancelEffect() {
        lastSoundProgress = 0f;
        Location center = getCenterLocation();
        World world = this.worldService.getWorld(WorldType.GAME);

        world.playSound(center, Sound.BLOCK_BEACON_DEACTIVATE, SoundCategory.PLAYERS, 1.0f, 0.8f);
        world.playSound(center, Sound.ENTITY_ITEM_BREAK, SoundCategory.PLAYERS, 0.5f, 0.5f);

        world.spawnParticle(
                Particle.SMOKE,
                center.clone().add(0, height / 2, 0),
                30, 0.5, 0.5, 0.5, 0.05
        );

        world.spawnParticle(
                Particle.DUST,
                center.clone().add(0, 0.5, 0),
                20, 0.5, 0.3, 0.5, 0,
                new Particle.DustOptions(Color.RED, 0.8f)
        );
    }

    // ========== Utility ==========

    private void spawnDust(double x, double y, double z, Particle.DustOptions dust) {
        World world = this.worldService.getWorld(WorldType.GAME);
        world.spawnParticle(Particle.DUST, x, y, z, 1, 0, 0, 0, 0, dust);
    }

    private double[][] getCorners() {
        return new double[][]{
                {minX, minZ},
                {maxX, minZ},
                {minX, maxZ},
                {maxX, maxZ}
        };
    }

    private Location getCenterLocation() {
        World world = this.worldService.getWorld(WorldType.GAME);
        return new Location(world, centerX, centerY, centerZ);
    }

    private boolean isInsideBounds(double x, double z) {
        return x >= minX && x <= maxX && z >= minZ && z <= maxZ;
    }

    private Color interpolateColor(Color from, Color to, float ratio) {
        int r = (int) (from.getRed() + (to.getRed() - from.getRed()) * ratio);
        int g = (int) (from.getGreen() + (to.getGreen() - from.getGreen()) * ratio);
        int b = (int) (from.getBlue() + (to.getBlue() - from.getBlue()) * ratio);
        return Color.fromRGB(
                Math.clamp(r, 0, 255),
                Math.clamp(g, 0, 255),
                Math.clamp(b, 0, 255)
        );
    }

    private enum VisualState {
        IDLE,
        REVIVING,
        COMPLETING
    }
}