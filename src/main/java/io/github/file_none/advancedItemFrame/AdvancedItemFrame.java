package io.github.file_none.advancedItemFrame;

import io.github.file_none.advancedItemFrame.listeners.FrameInteractionListener;
import org.bukkit.NamespacedKey;
import org.bukkit.plugin.java.JavaPlugin;

public final class AdvancedItemFrame extends JavaPlugin {

    public static NamespacedKey ITEM_FRAME_LOCK;

    @Override
    public void onEnable() {
        ITEM_FRAME_LOCK = new NamespacedKey(this, "item_frame_lock");

        this.getServer()
                .getPluginManager()
                .registerEvents(new FrameInteractionListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
