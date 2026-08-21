package com.example.moreequipmentenchants.enchantment;

import com.example.moreequipmentenchants.MoreEquipmentEnchants;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;

public class KnockbackProtectionEnchantment extends Enchantment {

    public KnockbackProtectionEnchantment() {
        super(Rarity.UNCOMMON,
                EnchantmentCategory.ARMOR,
                new EquipmentSlot[]{
                        EquipmentSlot.HEAD,
                        EquipmentSlot.CHEST,
                        EquipmentSlot.LEGS,
                        EquipmentSlot.FEET
                });
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public int getMinLevel() {
        return 1;
    }

    @Override
    public int getMinCost(int level) {
        return 10 + 20 * (level - 1);
    }

    @Override
    public int getMaxCost(int level) {
        return getMinCost(level) + 50;
    }

    @Override
    protected boolean checkCompatibility(Enchantment other) {
        if (other == Enchantments.ALL_DAMAGE_PROTECTION ||
            other == Enchantments.BLAST_PROTECTION ||
            other == Enchantments.PROJECTILE_PROTECTION ||
            other == Enchantments.FIRE_PROTECTION ||
            other == Enchantments.FALL_PROTECTION ||
            other == MoreEquipmentEnchants.MORE_PROTECTION.get() ||
            other == MoreEquipmentEnchants.BLAST_PROTECTION.get() ||
            other == MoreEquipmentEnchants.PROJECTILE_PROTECTION.get() ||
            other == MoreEquipmentEnchants.FIRE_PROTECTION.get() ||
            other == MoreEquipmentEnchants.FEATHER_FALLING.get()) {
            return true;
        }
        return super.checkCompatibility(other);
    }
}
