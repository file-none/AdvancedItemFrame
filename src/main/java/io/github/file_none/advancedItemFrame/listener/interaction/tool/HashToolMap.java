package io.github.file_none.advancedItemFrame.listener.interaction.tool;

import org.bukkit.Material;
import org.bukkit.Tag;

import java.util.HashMap;

public class HashToolMap<T> implements ToolMap<T> {

    private final HashMap<Material, T> MATERIAL_MAP = new HashMap<>();
    private final HashMap<Tag<Material>, T> TAG_MAP = new HashMap<>();

    @Override
    public void put(Material tool, T value) {
        MATERIAL_MAP.put(tool, value);
    }

    @Override
    public void put(Tag<Material> toolTag, T value) {
        TAG_MAP.put(toolTag, value);
    }

    @Override
    public T get(Material tool) {
        T result = MATERIAL_MAP.get(tool);

        if (result == null) {
            for (Tag<Material> tag : TAG_MAP.keySet()) {
                if (tag.isTagged(tool)) return TAG_MAP.get(tag);
            }
        }

        return result;
    }

    @Override
    public boolean contains(Material tool) {
        boolean result = MATERIAL_MAP.containsKey(tool);

        if (!result) {
            for (Tag<Material> tag : TAG_MAP.keySet()) {
                if (tag.isTagged(tool)) return true;
            }
        }

        return result;
    }
}
