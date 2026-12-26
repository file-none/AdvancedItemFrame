package io.github.file_none.advancedItemFrame.utils;

import io.papermc.paper.datacomponent.DataComponentTypes;
import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;

public abstract class ItemUtils {
    public static boolean isDamagable(ItemStack item) {
        return item.getData(DataComponentTypes.MAX_DAMAGE) != null && !item.hasData(DataComponentTypes.UNBREAKABLE);
    }

    public static void damageOrSubtract(ItemStack item, LivingEntity livingEntity) {
        if (isDamagable(item))
            item.damage(1, livingEntity);
        else
            item.subtract(1);
    }
}
