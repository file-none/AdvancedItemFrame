package io.github.file_none.advancedItemFrame.utils;

import org.bukkit.entity.LivingEntity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.Damageable;
import org.bukkit.inventory.meta.ItemMeta;

public abstract class ItemUtils {
    public static boolean isDamagable(ItemStack item) {
        ItemMeta itemMeta = item.getItemMeta();
        return itemMeta instanceof Damageable damageable && damageable.hasMaxDamage();
    }

    public static void itemDamageOrRemove(ItemStack item, LivingEntity livingEntity) {
        if (ItemUtils.isDamagable(item))
            item.damage(1, livingEntity);
        else
            item.subtract(1);
    }
}
