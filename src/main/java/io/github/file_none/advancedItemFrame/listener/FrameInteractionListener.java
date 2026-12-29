package io.github.file_none.advancedItemFrame.listener;
import io.github.file_none.advancedItemFrame.listener.interaction.FrameInteractionTypes;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.HashToolMap;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.effect.ToolEffect;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.effect.ToolEffectPlayer;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator.ItemFrameModificator;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.state.ItemFrameStateCodec;
import io.github.file_none.advancedItemFrame.utils.ItemUtils;
import org.bukkit.*;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.ItemStack;

import java.util.EnumSet;

public class FrameInteractionListener implements Listener {

    private static final ItemFrameStateCodec itemFrameStateCodec = new ItemFrameStateCodec();

    private static final HashToolMap<ItemFrameModificator> TOOL_MODIFICATOR_MAP = new HashToolMap<>();
    private static final HashToolMap<ToolEffect> TOOL_EFFECT_MAP = new HashToolMap<>();

    private static final EnumSet<GameMode> creativeModSet = EnumSet.of(
            GameMode.CREATIVE, GameMode.SPECTATOR
    );

    static {
        TOOL_MODIFICATOR_MAP.put(Material.SHEARS,
                new ItemFrameModificator(ItemFrameModificator.VISIBLE, ItemFrameModificator.Types.SWITCH)
                );
        TOOL_EFFECT_MAP.put(Material.SHEARS,
                    new ToolEffect(
                            Sound.ITEM_BRUSH_BRUSHING_GRAVEL,
                            new ToolEffect.ParticleData<>(
                                    Particle.CLOUD,
                                    .2, .2, .2,
                                    .03,
                                    7,
                                    null
                            )
                    )
                );
        TOOL_MODIFICATOR_MAP.put(Material.GLOW_INK_SAC,
                new ItemFrameModificator(ItemFrameModificator.GLOW, ItemFrameModificator.Types.APPLY)
        );
        TOOL_EFFECT_MAP.put(Material.GLOW_INK_SAC,
                new ToolEffect(
                        Sound.ITEM_GLOW_INK_SAC_USE,
                        new ToolEffect.ParticleData<>(
                                Particle.GLOW,
                                .2, .2, .2,
                                .0,
                                7,
                                null
                        )
                )
        );
        TOOL_MODIFICATOR_MAP.put(Material.INK_SAC,
                new ItemFrameModificator(ItemFrameModificator.GLOW, ItemFrameModificator.Types.DENY)
        );
        TOOL_EFFECT_MAP.put(Material.INK_SAC,
                new ToolEffect(
                        Sound.ITEM_INK_SAC_USE,
                        new ToolEffect.ParticleData<>(
                                Particle.DUST.builder()
                                        .color(Color.fromARGB(255, 25, 25, 51), 2F)
                                        .particle(),
                                .2, .2, .2,
                                .0,
                                7,
                                new Particle.DustOptions(Color.fromARGB(255, 25, 25, 51), 2F)
                        )
                )
        );
        TOOL_MODIFICATOR_MAP.put(Material.HONEYCOMB,
                new ItemFrameModificator(ItemFrameModificator.LOCK, ItemFrameModificator.Types.APPLY)
        );
        TOOL_EFFECT_MAP.put(Material.HONEYCOMB,
                new ToolEffect(
                        Sound.ITEM_HONEYCOMB_WAX_ON,
                        new ToolEffect.ParticleData<>(
                                Particle.WAX_ON,
                                .2, .2, .2,
                                .1,
                                7,
                                null
                        )
                )
        );
        TOOL_MODIFICATOR_MAP.put(Tag.ITEMS_AXES,
                new ItemFrameModificator(ItemFrameModificator.LOCK, ItemFrameModificator.Types.DENY)
        );
        TOOL_EFFECT_MAP.put(Tag.ITEMS_AXES,
                new ToolEffect(
                        Sound.ITEM_AXE_WAX_OFF,
                        new ToolEffect.ParticleData<>(
                                Particle.WAX_OFF,
                                .2, .2, .2,
                                .1,
                                7,
                                null
                        )
                )
        );
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof ItemFrame itemFrame)) return;

        FrameInteractionTypes interactionType = FrameInteractionTypes.extract(event, TOOL_MODIFICATOR_MAP);
        Player player = event.getPlayer();
        ItemStack item = player.getInventory().getItem(event.getHand());
        Material material = item.getType();
        int oldFrameState = itemFrameStateCodec.extract(itemFrame);
        int newFrameState = oldFrameState;
        int bitMask;

        /*
        String msg = """
                ItemFrame: %s
                InteractionType: %s
                OldState(gvl): %s
                BitMask(gvl): %s
                NewState(gvl): %s
                """;
        */

        switch (interactionType) {
            case TOOL -> {
                event.setCancelled(true);
                boolean fail = true;

                ItemFrameModificator modificator = TOOL_MODIFICATOR_MAP.get(material);
                bitMask = modificator.getBitMask();

                if ((oldFrameState & ItemFrameModificator.LOCK) == 0 || (bitMask == ItemFrameModificator.LOCK)) {
                    newFrameState = modificator.apply(oldFrameState);

                    if (itemFrameStateCodec.apply(itemFrame, newFrameState)) {
                        if (!(creativeModSet.contains(player.getGameMode())))
                            ItemUtils.damageOrSubtract(item, player);

                        if (TOOL_EFFECT_MAP.contains(material))
                            ToolEffectPlayer.play(
                                    TOOL_EFFECT_MAP.get(material),
                                    itemFrame
                            );
                        fail = false;
                    }
                }
                if (fail)
                    ToolEffectPlayer.play(
                            ToolEffect.FAIL,
                            itemFrame
                    );
            }
            case ROTATE -> {
                if ((oldFrameState & ItemFrameModificator.LOCK) != 0) {
                    event.setCancelled(true);
                    ToolEffectPlayer.play(
                            ToolEffect.FAIL,
                            itemFrame
                    );
                }
            }
        }

        /*
        player.sendMessage(msg.formatted(
                itemFrame.getUniqueId(),
                interactionType,
                intToBitString(oldFrameState),
                intToBitString(bitMask),
                intToBitString(newFrameState)
        ));
        */
    }

    private static String intToBitString(int a) {
        return String.format("%3s", Integer.toBinaryString(a & 0b111)).replace(' ', '0');
    }
}
