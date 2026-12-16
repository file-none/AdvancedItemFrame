package io.github.file_none.advancedItemFrame.state;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import org.bukkit.Location;
import org.bukkit.Rotation;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ItemFrame;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataContainer;
import org.bukkit.persistence.PersistentDataType;

public class ItemFrameStateConsumer {

    private final ItemFrameStateExtractor extractor;

    public ItemFrameStateConsumer() {
        this.extractor = new ItemFrameStateExtractor();
    }

    public boolean consume(ItemFrameState state, ItemFrame frame) {
           ItemFrameState initialState = extractor.extract(frame);
           if (initialState.equals(state)) return false;

           if (initialState.glow() ^ state.glow()) {
               ItemStack item = frame.getItem();
               boolean visible = frame.isVisible();
               PersistentDataContainer persistentDataContainer = frame.getPersistentDataContainer();
               BlockFace blockFace = frame.getAttachedFace();
               Rotation rotation = frame.getRotation();
               Location location = frame.getLocation();

           }

           if (initialState.visible() ^ state.visible()) {
               frame.setVisible(state.visible());
           }

           if (initialState.lock() ^ state.lock()) {
               frame.getPersistentDataContainer().set(
                       AdvancedItemFrame.ITEM_FRAME_LOCK,
                       PersistentDataType.BOOLEAN,
                       state.lock()
               );
           }

           return true;
    }
}
