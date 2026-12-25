package io.github.file_none.advancedItemFrame.state;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import io.github.file_none.advancedItemFrame.modificator.ItemFrameModificator;
import org.bukkit.Location;
import org.bukkit.Rotation;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.GlowItemFrame;
import org.bukkit.entity.ItemFrame;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public class ItemFrameStateConsumer {

    private final ItemFrameStateExtractor extractor;

    public ItemFrameStateConsumer(ItemFrameStateExtractor extractor) {
        this.extractor = extractor;
    }

    public boolean consume(int state, ItemFrame frame) {
           int initialState = extractor.extract(frame);
           if (initialState == state) return false;

           if (((initialState ^ state) & ItemFrameModificator.GLOW) != 0) {

               Class<? extends ItemFrame> frameClass = ((state & ItemFrameModificator.GLOW) != 0) ? GlowItemFrame.class : ItemFrame.class;

               ItemStack item = frame.getItem();
               BlockFace blockFace = frame.getFacing();
               Rotation rotation = frame.getRotation();
               Location location = frame.getLocation();
               boolean visible = frame.isVisible();
               boolean lock = frame.getPersistentDataContainer().getOrDefault(
                       AdvancedItemFrame.ITEM_FRAME_LOCK,
                       PersistentDataType.BOOLEAN,
                       false
               );

               frame.remove();

               frame = frame.getWorld().spawn(location, frameClass, anyFrame -> {
                   anyFrame.setFacingDirection(blockFace, true);
                   anyFrame.setItem(item);
                   anyFrame.setRotation(rotation);
                   anyFrame.setVisible(visible);
                   anyFrame.getPersistentDataContainer().set(
                           AdvancedItemFrame.ITEM_FRAME_LOCK,
                           PersistentDataType.BOOLEAN,
                           lock
                   );
               });
           }
           if (((initialState ^ state) & ItemFrameModificator.VISIBLE) != 0) {
               frame.setVisible((state & ItemFrameModificator.VISIBLE) != 0);
           }

           if (((initialState ^ state) & ItemFrameModificator.LOCK) != 0) {
               frame.getPersistentDataContainer().set(
                       AdvancedItemFrame.ITEM_FRAME_LOCK,
                       PersistentDataType.BOOLEAN,
                       (state & ItemFrameModificator.LOCK) != 0
               );
           }

           return true;
    }
}
