package io.github.file_none.advancedItemFrame.state;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import org.bukkit.entity.GlowItemFrame;
import org.bukkit.entity.ItemFrame;
import org.bukkit.persistence.PersistentDataType;

public class ItemFrameStateExtractor {

    public ItemFrameState extract(ItemFrame itemFrame) {
        return new ItemFrameState(
                itemFrame instanceof GlowItemFrame,
                itemFrame.isVisible(),
                itemFrame.getPersistentDataContainer().getOrDefault(
                        AdvancedItemFrame.ITEM_FRAME_LOCK,
                        PersistentDataType.BOOLEAN,
                        false
                )
        );
    }
}
