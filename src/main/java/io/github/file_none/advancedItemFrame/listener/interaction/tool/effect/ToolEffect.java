package io.github.file_none.advancedItemFrame.listener.interaction.tool.effect;

import org.bukkit.Particle;
import org.bukkit.Sound;

public record ToolEffect(
    Sound sound,
    ParticleData particleData
) {
    public record ParticleData(
            Particle particle,
            double x,
            double y,
            double z,
            double offsetX,
            double offsetY,
            double offsetZ,
            double speed,
            int countParticles
    ) {}
}
