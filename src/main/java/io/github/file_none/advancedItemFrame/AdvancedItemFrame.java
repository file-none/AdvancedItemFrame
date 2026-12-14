package io.github.file_none.advancedItemFrame;

import io.github.file_none.advancedItemFrame.listeners.FrameInteractionListener;
import org.bukkit.plugin.java.JavaPlugin;

public final class AdvancedItemFrame extends JavaPlugin {

    @Override
    public void onEnable() {
        this.getServer().getPluginManager().registerEvents(new FrameInteractionListener(), this);
    }

    @Override
    public void onDisable() {
        // Plugin shutdown logic
    }
}
