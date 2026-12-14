package io.github.file_none.advancedItemFrame.interaction;

import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEntityEvent;

import java.util.HashSet;

public enum FrameInteractionTypes {
    TOOL,
    ROTATE,
    PLACE,
    ERROR;

    private static final HashSet<String> TOOL_SET = new HashSet<>();
    static {
        TOOL_SET.add("SHEARS");
        TOOL_SET.add("INK_SAC");
        TOOL_SET.add("GLOW_INK_SAC");
        TOOL_SET.add("HONEYCOMB");
        TOOL_SET.add("IRON_AXE");
    }

    public static FrameInteractionTypes extract(PlayerInteractEntityEvent e) {
        if (!(e.getRightClicked() instanceof ItemFrame frame))
            return ERROR;

        Player p = e.getPlayer();
        boolean isSneaking = p.isSneaking();
        boolean isEmptyItemFrame = frame.getItem().getType().isAir();
        String material = p.getInventory().getItem(e.getHand()).getType().toString();

        if (TOOL_SET.contains(material) && isSneaking)
            return TOOL;
        else if (isEmptyItemFrame)
            return PLACE;
        else
            return ROTATE;
    }
}
