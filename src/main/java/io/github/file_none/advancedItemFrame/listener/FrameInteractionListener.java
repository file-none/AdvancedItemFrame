package io.github.file_none.advancedItemFrame.listener;
import io.github.file_none.advancedItemFrame.interaction.FrameInteractionTypes;
import io.github.file_none.advancedItemFrame.modificator.ItemFrameModificator;
import io.github.file_none.advancedItemFrame.modificator.ToolModificatorMap;
import io.github.file_none.advancedItemFrame.state.ItemFrameStateConsumer;
import io.github.file_none.advancedItemFrame.state.ItemFrameStateExtractor;
import org.bukkit.Material;
import org.bukkit.Tag;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public class FrameInteractionListener implements Listener {

    private static final ItemFrameStateExtractor stateExtractor = new ItemFrameStateExtractor();
    private static final ItemFrameStateConsumer stateConsumer = new ItemFrameStateConsumer(stateExtractor);

    private static final ToolModificatorMap TOOL_MAP = new ToolModificatorMap();

    static {
        TOOL_MAP.put(Material.SHEARS,
                new ItemFrameModificator(ItemFrameModificator.VISIBLE, ItemFrameModificator.Types.SWITCH)
                );
        TOOL_MAP.put(Material.GLOW_INK_SAC,
                new ItemFrameModificator(ItemFrameModificator.GLOW, ItemFrameModificator.Types.APPLY)
        );
        TOOL_MAP.put(Material.INK_SAC,
                new ItemFrameModificator(ItemFrameModificator.GLOW, ItemFrameModificator.Types.DENY)
        );
        TOOL_MAP.put(Material.HONEYCOMB,
                new ItemFrameModificator(ItemFrameModificator.LOCK, ItemFrameModificator.Types.APPLY)
        );
        TOOL_MAP.put(Tag.ITEMS_AXES,
                new ItemFrameModificator(ItemFrameModificator.LOCK, ItemFrameModificator.Types.DENY)
        );
    }

    @EventHandler(priority = EventPriority.LOW)
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof ItemFrame itemFrame)) return;

        FrameInteractionTypes interactionType = FrameInteractionTypes.extract(event, TOOL_MAP);
        Player player = event.getPlayer();
        Material material = player.getInventory().getItem(event.getHand()).getType();
        int oldFrameState = stateExtractor.extract(itemFrame);
        int newFrameState = oldFrameState;
        int bitMask = 0;

        player.sendMessage("Stage is %d".formatted(0));

        String msg = """
                ItemFrame: %s
                InteractionType: %s
                OldState(gvl): %s
                BitMask(gvl): %s
                NewState(gvl): %s
                """;


        switch (interactionType) {
            case TOOL -> {
                event.setCancelled(true);

                ItemFrameModificator modificator = TOOL_MAP.get(material);
                bitMask = modificator.getBitMask();

                if ((oldFrameState & ItemFrameModificator.LOCK) == 0 || (bitMask == ItemFrameModificator.LOCK)) {
                    newFrameState = modificator.apply(oldFrameState);
                    stateConsumer.consume(newFrameState, itemFrame);
                }
            }
            case ROTATE -> {
                if ((oldFrameState & ItemFrameModificator.LOCK) != 0)
                    event.setCancelled(true);
            }
        }
        /*
        player.sendMessage(msg.formatted(
                itemFrame.getUniqueId(),
                interactionType,
                intToBitString(oldFrameState),
                intToBitString(bitMask),
                intToBitString(newFrameState)
        ));*/
    }

    private static String intToBitString(int a) {
        return String.format("%3s", Integer.toBinaryString(a & 0b111)).replace(' ', '0');
    }
}
