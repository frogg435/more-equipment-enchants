package com.example.moreequipmentenchants.enchantment;

import com.example.moreequipmentenchants.MoreEquipmentEnchants;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentCategory;
import net.minecraft.world.item.enchantment.Enchantments;

public abstract class AbstractProtectionEnchantment extends Enchantment {

    public AbstractProtectionEnchantment(Rarity rarity, EnchantmentCategory category, EquipmentSlot[] slots) {
        super(rarity, category, slots);
    }

    @Override
    public int getMinLevel() {
        return 5;
    }

    @Override
    public int getMaxLevel() {
        return 5;
    }

    @Override
    public int getMinCost(int level) {
        return 5 + 15 * (level - 1);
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
            other == Enchantments.FIRE_PROTECTION) {
            return false;
        }

        if (other == MoreEquipmentEnchants.MORE_PROTECTION.get() ||
            other == MoreEquipmentEnchants.BLAST_PROTECTION.get() ||
            other == MoreEquipmentEnchants.PROJECTILE_PROTECTION.get() ||
            other == MoreEquipmentEnchants.FIRE_PROTECTION.get()) {
            return false;
        }

        return super.checkCompatibility(other);
    }
}
