package io.github.file_none.advancedItemFrame.listener;
import io.github.file_none.advancedItemFrame.interaction.FrameInteractionTypes;
import io.github.file_none.advancedItemFrame.state.ItemFrameStateExtractor;
import org.bukkit.Material;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.inventory.ItemStack;

public class FrameInteractionListener implements Listener {

    private static final ItemFrameStateExtractor stateExtractor = new ItemFrameStateExtractor();

    @EventHandler
    public void onPlayerInteractEntity(PlayerInteractEntityEvent event) {
        if (!(event.getRightClicked() instanceof ItemFrame itemFrame)) return;

        Player player = event.getPlayer();
        EquipmentSlot hand = event.getHand();
        ItemStack item = player.getInventory().getItem(hand);
        Material material = item.getType();

        player.sendMessage(FrameInteractionTypes.extract(event).toString());
        player.sendMessage(String.valueOf(stateExtractor.extract(itemFrame)));
    }
}
