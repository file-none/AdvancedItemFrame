package io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator;

import org.bukkit.Material;
import org.bukkit.Tag;

import java.util.HashMap;

public class ToolModificatorMap {

    private final HashMap<Material, ItemFrameModificator> MATERIAL_MODIFICATOR_MAP = new HashMap<>();
    private final HashMap<Tag<Material>, ItemFrameModificator> TAG_MODIFICATOR_MAP = new HashMap<>();

    public void put(Material item, ItemFrameModificator modificator) {
        MATERIAL_MODIFICATOR_MAP.put(item, modificator);
    }

    public void put(Tag<Material> item, ItemFrameModificator modificator) {
        TAG_MODIFICATOR_MAP.put(item, modificator);
    }

    public ItemFrameModificator get(Material item) {
        ItemFrameModificator result = MATERIAL_MODIFICATOR_MAP.get(item);

        if (result == null) {
            for (Tag<Material> tag : TAG_MODIFICATOR_MAP.keySet()) {
                if (tag.isTagged(item)) return TAG_MODIFICATOR_MAP.get(tag);
            }
        }

        return result;
    }

    public boolean contains(Material item) {
        boolean result = MATERIAL_MODIFICATOR_MAP.containsKey(item);

        if (!result) {
            for (Tag<Material> tag : TAG_MODIFICATOR_MAP.keySet()) {
                if (tag.isTagged(item)) return true;
            }
        }

        return result;
    }
}
