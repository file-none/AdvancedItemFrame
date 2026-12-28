package io.github.file_none.advancedItemFrame.listener.interaction;

import io.github.file_none.advancedItemFrame.listener.interaction.tool.HashToolMap;
import io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator.ItemFrameModificator;
import org.bukkit.Material;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.Player;
import org.bukkit.event.player.PlayerInteractEntityEvent;

public enum FrameInteractionTypes {
    TOOL,
    ROTATE,
    PLACE,
    ERROR;

    public static FrameInteractionTypes extract(PlayerInteractEntityEvent e, HashToolMap<ItemFrameModificator> toolMap) {
        if (!(e.getRightClicked() instanceof ItemFrame frame))
            return ERROR;

        Player p = e.getPlayer();
        boolean isSneaking = p.isSneaking();
        boolean isEmptyItemFrame = frame.getItem().getType().isAir();
        Material material = p.getInventory().getItem(e.getHand()).getType();

        if (toolMap.contains(material) && isSneaking)
            return TOOL;
        else if (isEmptyItemFrame)
            return PLACE;
        else
            return ROTATE;
    }
}
