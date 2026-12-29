package io.github.file_none.advancedItemFrame.listener.interaction.tool.effect;

import com.destroystokyo.paper.ParticleBuilder;
import org.bukkit.*;
import org.bukkit.entity.ItemFrame;

public class ToolEffectPlayer {

    public static void play(ToolEffect effect, ItemFrame frame) {
        World world = frame.getWorld();
        ToolEffect.ParticleData<? extends Particle.DustOptions> particleData = effect.particleData();
        world.playSound(
                frame,
                effect.sound(),
                SoundCategory.PLAYERS,
                15, 1F
        );
        if (particleData == null) return;
        if (particleData.data() != null)
            particleData.particle().builder()
                    .location(frame.getLocation())
                    .count(particleData.countParticles())
                    .offset(
                            particleData.offsetX(),
                            particleData.offsetY(),
                            particleData.offsetZ()
                    )
                    .speed(particleData.speed())
                    .data(particleData.data())
                    .spawn();
        else
            world.spawnParticle(
                    particleData.particle(),
                    frame.getLocation(),
                    particleData.countParticles(),
                    particleData.offsetX(),
                    particleData.offsetY(),
                    particleData.offsetZ(),
                    particleData.speed()
            );
    }
}
