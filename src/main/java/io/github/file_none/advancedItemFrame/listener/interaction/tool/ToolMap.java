package io.github.file_none.advancedItemFrame.listener.interaction.tool;

import org.bukkit.Material;
import org.bukkit.Tag;

public interface ToolMap<T> {
    void put(Material tool, T value);

    void put(Tag<Material> toolTag, T value);

    T get(Material tool);

    boolean contains(Material tool);
}
