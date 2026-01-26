// ==================== ReviveTargetVisualEffect.java ====================
package com.goneworlds.core.daemon.revive.visual.progression;

import org.bukkit.*;
import org.bukkit.entity.Player;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.atomic.AtomicReference;

public class ReviveTargetVisualEffect {

    private static final long COMPLETION_DURATION_TICKS = 60L; // 3 seconds

    private final Plugin plugin;
    private final Player target;
    private final AtomicReference<EffectState> state = new AtomicReference<>(EffectState.REVIVING);
    private BukkitTask renderTask;
    private BukkitTask completionStopTask;
    private float progress = 0f;
    private float animationTick = 0f;

    public ReviveTargetVisualEffect(@NotNull Plugin plugin, @NotNull Player target) {
        this.plugin = plugin;
        this.target = target;
    }

    public void start() {
        if (renderTask != null) return;

        this.state.set(EffectState.REVIVING);
        this.renderTask = plugin.getServer().getScheduler().runTaskTimer(
                plugin,
                this::render,
                0L,
                2L
        );
    }

    public void stop() {
        cancelTasks();
    }

    public void setProgress(float progress) {
        this.progress = Math.clamp(progress, 0f, 1f);
    }

    /**
     * Called when revive is complete. Continues the effect for 3 seconds with a celebration animation.
     */
    public void complete() {
        this.progress = 1f;
        this.state.set(EffectState.COMPLETED);

        // Play completion burst
        playCompletionBurst();

        // Schedule stop after 3 seconds
        this.completionStopTask = plugin.getServer().getScheduler().runTaskLater(
                plugin,
                this::stop,
                COMPLETION_DURATION_TICKS
        );
    }

    private void cancelTasks() {
        if (renderTask != null) {
            renderTask.cancel();
            renderTask = null;
        }
        if (completionStopTask != null) {
            completionStopTask.cancel();
            completionStopTask = null;
        }
    }

    private void render() {
        if (!target.isOnline()) {
            stop();
            return;
        }

        animationTick += 0.2f;
        if (animationTick > Math.PI * 2) animationTick = 0f;

        Location loc = target.getLocation();
        World world = target.getWorld();

        switch (state.get()) {
            case REVIVING -> renderRevivingState(world, loc);
            case COMPLETED -> renderCompletedState(world, loc);
        }
    }

    // ========== REVIVING State ==========

    private void renderRevivingState(World world, Location loc) {
        renderRotatingCircle(world, loc);
        renderLightColumn(world, loc);
        renderSoulParticles(world, loc);
        renderHealingAura(world, loc);

        if (progress > 0.5f) {
            renderBodyReformation(world, loc);
        }
    }

    // ========== COMPLETED State (3 seconds after revive) ==========

    private void renderCompletedState(World world, Location loc) {
        // Celebratory rotating rings
        renderCelebrationRings(world, loc);

        // Floating sparkles
        renderFloatingSparkles(world, loc);

        // Gentle healing aura
        renderGentleAura(world, loc);

        // Occasional hearts
        if (animationTick < 0.4f) {
            renderHearts(world, loc);
        }
    }

    private void renderCelebrationRings(World world, Location loc) {
        // Two counter-rotating rings
        int particleCount = 8;
        double radius = 1.2 + 0.1 * Math.sin(animationTick * 2);

        for (int i = 0; i < particleCount; i++) {
            // Ring 1 - clockwise
            double angle1 = animationTick * 1.5 + (i * Math.PI * 2 / particleCount);
            double x1 = loc.getX() + Math.cos(angle1) * radius;
            double z1 = loc.getZ() + Math.sin(angle1) * radius;
            double y1 = loc.getY() + 1.0;

            world.spawnParticle(
                    Particle.DUST,
                    x1, y1, z1,
                    1, 0, 0, 0, 0,
                    new Particle.DustOptions(Color.fromRGB(100, 255, 150), 0.8f)
            );

            // Ring 2 - counter-clockwise, different height
            double angle2 = -animationTick * 1.2 + (i * Math.PI * 2 / particleCount);
            double x2 = loc.getX() + Math.cos(angle2) * (radius * 0.7);
            double z2 = loc.getZ() + Math.sin(angle2) * (radius * 0.7);
            double y2 = loc.getY() + 1.5;

            world.spawnParticle(
                    Particle.DUST,
                    x2, y2, z2,
                    1, 0, 0, 0, 0,
                    new Particle.DustOptions(Color.fromRGB(200, 255, 200), 0.6f)
            );
        }
    }

    private void renderFloatingSparkles(World world, Location loc) {
        // Random sparkles rising up
        if (Math.random() < 0.3) {
            double offsetX = (Math.random() - 0.5) * 1.5;
            double offsetZ = (Math.random() - 0.5) * 1.5;
            double y = loc.getY() + Math.random() * 2;

            world.spawnParticle(
                    Particle.END_ROD,
                    loc.getX() + offsetX, y, loc.getZ() + offsetZ,
                    1, 0, 0.05, 0, 0.02
            );
        }

        // Electric sparks
        if (Math.random() < 0.15) {
            world.spawnParticle(
                    Particle.ELECTRIC_SPARK,
                    loc.getX() + (Math.random() - 0.5) * 0.8,
                    loc.getY() + 1 + Math.random() * 0.5,
                    loc.getZ() + (Math.random() - 0.5) * 0.8,
                    1, 0.1, 0.1, 0.1, 0.02
            );
        }
    }

    private void renderGentleAura(World world, Location loc) {
        // Soft green aura
        world.spawnParticle(
                Particle.COMPOSTER,
                loc.getX(), loc.getY() + 1, loc.getZ(),
                1, 0.3, 0.4, 0.3, 0.01
        );

        // Occasional glow
        if (Math.random() < 0.1) {
            world.spawnParticle(
                    Particle.GLOW,
                    loc.getX() + (Math.random() - 0.5) * 0.5,
                    loc.getY() + 0.5 + Math.random(),
                    loc.getZ() + (Math.random() - 0.5) * 0.5,
                    1, 0, 0, 0, 0
            );
        }
    }

    private void renderHearts(World world, Location loc) {
        world.spawnParticle(
                Particle.HEART,
                loc.getX() + (Math.random() - 0.5),
                loc.getY() + 1.5 + Math.random() * 0.5,
                loc.getZ() + (Math.random() - 0.5),
                1, 0, 0, 0, 0
        );
    }

    private void playCompletionBurst() {
        if (!target.isOnline()) return;

        World world = target.getWorld();
        Location loc = target.getLocation();

        // Sound
        world.playSound(loc, Sound.ENTITY_PLAYER_LEVELUP, SoundCategory.PLAYERS, 1.0f, 1.2f);
        world.playSound(loc, Sound.ITEM_TOTEM_USE, SoundCategory.PLAYERS, 0.3f, 1.5f);

        // Burst of particles
        world.spawnParticle(
                Particle.TOTEM_OF_UNDYING,
                loc.clone().add(0, 1, 0),
                50, 0.5, 0.8, 0.5, 0.15
        );

        world.spawnParticle(
                Particle.END_ROD,
                loc.clone().add(0, 1, 0),
                25, 0.3, 0.5, 0.3, 0.08
        );

        // Flash for the revived player
        target.spawnParticle(Particle.FLASH, loc.clone().add(0, 1, 0), 1);
    }

    // ========== REVIVING Render Components ==========

    private void renderRotatingCircle(World world, Location loc) {
        double radius = 1.0 + 0.2 * Math.sin(animationTick);
        int particleCount = 12;

        for (int i = 0; i < particleCount; i++) {
            double angle = animationTick + (i * Math.PI * 2 / particleCount);
            double x = loc.getX() + Math.cos(angle) * radius;
            double z = loc.getZ() + Math.sin(angle) * radius;
            double y = loc.getY() + 0.1 + (progress * 1.8);

            float size = 0.6f + (progress * 0.4f);
            Color color = interpolateColor(
                    Color.fromRGB(100, 100, 100),
                    Color.fromRGB(50, 255, 100),
                    progress
            );

            world.spawnParticle(
                    Particle.DUST,
                    x, y, z,
                    1, 0, 0, 0, 0,
                    new Particle.DustOptions(color, size)
            );
        }
    }

    private void renderLightColumn(World world, Location loc) {
        double maxHeight = 3.0 * progress;

        for (double y = 0; y < maxHeight; y += 0.4) {
            world.spawnParticle(
                    Particle.END_ROD,
                    loc.getX(), loc.getY() + y, loc.getZ(),
                    1, 0.05, 0.05, 0.05, 0.01
            );
        }
    }

    private void renderSoulParticles(World world, Location loc) {
        if (progress < 0.2f) return;

        int souls = (int) (progress * 4);

        for (int i = 0; i < souls; i++) {
            double angle = animationTick * 2 + (i * Math.PI * 2 / souls);
            double startRadius = 2.0;
            double currentRadius = startRadius * (1 - progress);

            double x = loc.getX() + Math.cos(angle) * currentRadius;
            double z = loc.getZ() + Math.sin(angle) * currentRadius;
            double y = loc.getY() + 1.0 + Math.sin(animationTick + i) * 0.3;

            world.spawnParticle(Particle.SOUL, x, y, z, 1, 0.02, 0.02, 0.02, 0.01);
        }
    }

    private void renderHealingAura(World world, Location loc) {
        if (animationTick < 0.3f && progress > 0.3f) {
            world.spawnParticle(
                    Particle.HEART,
                    loc.getX() + (Math.random() - 0.5) * 0.8,
                    loc.getY() + 1.5 + Math.random() * 0.5,
                    loc.getZ() + (Math.random() - 0.5) * 0.8,
                    1, 0, 0, 0, 0
            );
        }

        world.spawnParticle(
                Particle.COMPOSTER,
                loc.getX(), loc.getY() + 1, loc.getZ(),
                2, 0.3, 0.5, 0.3, 0.01
        );
    }

    private void renderBodyReformation(World world, Location loc) {
        float intensity = (progress - 0.5f) * 2;

        Color reformColor = Color.fromRGB(
                (int) (150 + 105 * intensity),
                (int) (255 * intensity),
                (int) (150 + 105 * intensity)
        );

        double bodyHeight = 1.8 * intensity;

        for (double y = 0; y < bodyHeight; y += 0.3) {
            double radius = 0.3 * (1 - y / 1.8);

            world.spawnParticle(
                    Particle.DUST,
                    loc.getX() + (Math.random() - 0.5) * radius * 2,
                    loc.getY() + y,
                    loc.getZ() + (Math.random() - 0.5) * radius * 2,
                    1, 0, 0, 0, 0,
                    new Particle.DustOptions(reformColor, 0.5f)
            );
        }
    }

    // ========== Utility ==========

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

    private enum EffectState {
        REVIVING,
        COMPLETED
    }
}