package io.github.file_none.advancedItemFrame.state;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import io.github.file_none.advancedItemFrame.modificator.ItemFrameModificator;
import org.bukkit.entity.GlowItemFrame;
import org.bukkit.entity.ItemFrame;
import org.bukkit.persistence.PersistentDataType;

public class ItemFrameStateExtractor {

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
}
