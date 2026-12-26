package io.github.file_none.advancedItemFrame.state;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import io.github.file_none.advancedItemFrame.data.ItemFrameData;
import io.github.file_none.advancedItemFrame.modificator.ItemFrameModificator;
import org.bukkit.entity.GlowItemFrame;
import org.bukkit.entity.ItemFrame;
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
               ItemFrameData frameData = ItemFrameData.extract(frame);
               frame.remove();
               frame = frameData.world().spawn(frameData.location(), frameClass, frameData::consume);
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
