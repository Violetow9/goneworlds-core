package com.goneworlds.core.daemon.revive.visual.area;

import org.bukkit.Color;

public record ReviveAreaVisualConfig(
        long tickInterval,
        double particleSpacing,
        Color idleColor,
        Color activeColor,
        Color progressColor,
        float idleParticleSize,
        float activeParticleSize
) {
    public static ReviveAreaVisualConfig defaults() {
        return new ReviveAreaVisualConfig(
                3L,
                0.4,
                Color.fromRGB(80, 80, 80),
                Color.fromRGB(50, 205, 50),
                Color.fromRGB(0, 255, 127),
                0.8f,
                1.2f
        );
    }
}