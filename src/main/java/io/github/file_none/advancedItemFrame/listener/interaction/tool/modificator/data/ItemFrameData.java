package io.github.file_none.advancedItemFrame.listener.interaction.tool.modificator.data;

import io.github.file_none.advancedItemFrame.AdvancedItemFrame;
import org.bukkit.Location;
import org.bukkit.Rotation;
import org.bukkit.World;
import org.bukkit.block.BlockFace;
import org.bukkit.entity.ItemFrame;
import org.bukkit.inventory.ItemStack;
import org.bukkit.persistence.PersistentDataType;

public record ItemFrameData(
        World world,
        boolean visible,
        boolean lock,
        ItemStack item,
        Rotation rotation,
        Location location,
        BlockFace direction
) {
    public static ItemFrameData extract(ItemFrame itemFrame) {
        return new ItemFrameData(
                itemFrame.getWorld(),
                itemFrame.isVisible(),
                itemFrame.getPersistentDataContainer().getOrDefault(
                        AdvancedItemFrame.ITEM_FRAME_LOCK,
                        PersistentDataType.BOOLEAN,
                        false
                ),
                itemFrame.getItem(),
                itemFrame.getRotation(),
                itemFrame.getLocation(),
                itemFrame.getFacing()
        );
    }

    public void consume(ItemFrame itemFrame) {
        itemFrame.setFacingDirection(direction, true);
        itemFrame.setItem(item);
        itemFrame.setRotation(rotation);
        itemFrame.setVisible(visible);
        itemFrame.getPersistentDataContainer().set(
                AdvancedItemFrame.ITEM_FRAME_LOCK,
                PersistentDataType.BOOLEAN,
                lock
        );
    }
}
