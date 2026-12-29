package io.github.file_none.advancedItemFrame.listener.interaction.tool.effect;

import org.bukkit.Particle;
import org.bukkit.Sound;

public record ToolEffect(
    Sound sound,
    ParticleData<Particle.DustOptions> particleData
) {
    public static final ToolEffect FAIL = new ToolEffect(
            Sound.ENTITY_PLAYER_ATTACK_WEAK, null
    );

    public record ParticleData<T extends Particle.DustOptions>(
            Particle particle,
            double offsetX,
            double offsetY,
            double offsetZ,
            double speed,
            int countParticles,
            T data
    ) {}
}
