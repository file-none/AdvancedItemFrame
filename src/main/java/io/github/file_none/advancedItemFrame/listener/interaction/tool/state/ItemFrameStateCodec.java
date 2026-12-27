package io.github.file_none.advancedItemFrame.listener.interaction.tool.state;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator.data.ItemFrameData;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator.ItemFrameModificator;
import org.bukkit.entity.GlowItemFrame;
import org.bukkit.entity.ItemFrame;
import org.bukkit.persistence.PersistentDataType;

public class ItemFrameStateCodec {

    public int extract(ItemFrame itemFrame) {
        int result = 0b000;

        if (itemFrame instanceof GlowItemFrame)
            result |= ItemFrameModificator.GLOW;

        if (itemFrame.isVisible())
            result |= ItemFrameModificator.VISIBLE;

        if (itemFrame.getPersistentDataContainer().getOrDefault(
                AdvancedItemFrame.ITEM_FRAME_LOCK,
                PersistentDataType.BOOLEAN,
                false))
            result |= ItemFrameModificator.LOCK;


        return result;
    }

    public boolean apply(ItemFrame frame, int state) {
        int initialState = extract(frame);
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

    public static boolean hasFlag(int state, int mask) {
        return (state & mask) != 0;
    }
}
