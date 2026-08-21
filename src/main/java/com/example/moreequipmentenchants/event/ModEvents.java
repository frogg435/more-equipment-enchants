package com.example.moreequipmentenchants.event;

import com.example.moreequipmentenchants.MoreEquipmentEnchants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.EnchantedBookItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.entries.LootPoolEntryContainer;
import net.minecraft.world.level.storage.loot.functions.SetNbtFunction;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;
import net.minecraftforge.event.ItemAttributeModifierEvent;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

import java.util.UUID;

public class ModEvents {

    private static final UUID KNOCKBACK_RESISTANCE_UUID =
            UUID.fromString("b7c9e5a0-4f2b-4a3c-9f1b-6d8e2f3a1b4c");

    private static final UUID ARMOR_TOUGHNESS_UUID =
            UUID.fromString("e1f8a3d5-2c4e-4b6a-9d3c-7f5e8b2a1c3d");

    private static final UUID ATTACK_SPEED_UUID =
            UUID.fromString("a3b7d9e2-5f6a-4c8b-9e1f-3d7c2b8a5f1e");

    @SubscribeEvent
    public void onItemAttributeModifiers(ItemAttributeModifierEvent event) {
        EquipmentSlot slot = event.getSlotType();
        ItemStack stack = event.getItemStack();

        // 护甲附魔：击退保护、韧性增强
        if (slot == EquipmentSlot.HEAD || slot == EquipmentSlot.CHEST ||
            slot == EquipmentSlot.LEGS || slot == EquipmentSlot.FEET) {

            int knockbackLevel = stack.getEnchantmentLevel(
                    MoreEquipmentEnchants.KNOCKBACK_PROTECTION.get());
            if (knockbackLevel > 0) {
                event.addModifier(Attributes.KNOCKBACK_RESISTANCE,
                        new AttributeModifier(
                                KNOCKBACK_RESISTANCE_UUID,
                                "Knockback protection",
                                0.1D * knockbackLevel,
                                AttributeModifier.Operation.ADDITION));
            }

            int toughnessLevel = stack.getEnchantmentLevel(
                    MoreEquipmentEnchants.TOUGHNESS_BOOST.get());
            if (toughnessLevel > 0) {
                event.addModifier(Attributes.ARMOR_TOUGHNESS,
                        new AttributeModifier(
                                ARMOR_TOUGHNESS_UUID,
                                "Toughness boost",
                                1.0D * toughnessLevel,
                                AttributeModifier.Operation.ADDITION));
            }
        }

        // 主手武器/工具：快速攻击
        if (slot == EquipmentSlot.MAINHAND) {
            int fastAttackLevel = stack.getEnchantmentLevel(
                    MoreEquipmentEnchants.FAST_ATTACK.get());
            if (fastAttackLevel > 0) {
                event.addModifier(Attributes.ATTACK_SPEED,
                        new AttributeModifier(
                                ATTACK_SPEED_UUID,
                                "Fast attack",
                                0.2D * fastAttackLevel,
                                AttributeModifier.Operation.ADDITION));
            }
        }
    }

    @SubscribeEvent
    public void onLivingHurt(LivingHurtEvent event) {
        if (!(event.getEntity() instanceof Player player)) {
            return;
        }

        float amount = event.getAmount();
        DamageSource source = event.getSource();

        int protectionLevel = getTotalArmorEnchantmentLevel(
                player, MoreEquipmentEnchants.MORE_PROTECTION.get());
        if (protectionLevel > 0) {
            float reduction = Math.min(0.04F * protectionLevel, 0.8F);
            amount *= Math.max(0.0F, 1.0F - reduction);
        }

        if (source.is(DamageTypeTags.IS_EXPLOSION)) {
            int level = getTotalArmorEnchantmentLevel(
                    player, MoreEquipmentEnchants.BLAST_PROTECTION.get());
            if (level > 0) {
                amount *= Math.max(0.0F, 1.0F - Math.min(0.04F * level, 0.8F));
            }
        }

        if (source.is(DamageTypeTags.IS_PROJECTILE)) {
            int level = getTotalArmorEnchantmentLevel(
                    player, MoreEquipmentEnchants.PROJECTILE_PROTECTION.get());
            if (level > 0) {
                amount *= Math.max(0.0F, 1.0F - Math.min(0.04F * level, 0.8F));
            }
        }

        if (source.is(DamageTypeTags.IS_FALL)) {
            int level = getTotalArmorEnchantmentLevel(
                    player, MoreEquipmentEnchants.FEATHER_FALLING.get());
            if (level > 0) {
                amount *= Math.max(0.0F, 1.0F - Math.min(0.04F * level, 0.8F));
            }
        }

        if (source.is(DamageTypeTags.IS_FIRE)) {
            int level = getTotalArmorEnchantmentLevel(
                    player, MoreEquipmentEnchants.FIRE_PROTECTION.get());
            if (level > 0) {
                amount *= Math.max(0.0F, 1.0F - Math.min(0.04F * level, 0.8F));
            }
        }

        event.setAmount(amount);
    }

    @SubscribeEvent
    public void onLootTableLoad(LootTableLoadEvent event) {
        ResourceLocation name = event.getName();

        if (!"minecraft".equals(name.getNamespace()) ||
            !name.getPath().startsWith("chests/")) {
            return;
        }

        LootPool pool = LootPool.lootPool()
                .setRolls(UniformGenerator.between(0, 1))
                .add(createBookEntry(MoreEquipmentEnchants.KNOCKBACK_PROTECTION.get(), 5, 3))
                .add(createBookEntry(MoreEquipmentEnchants.FAST_ATTACK.get(), 3, 3))
                .add(createBookEntry(MoreEquipmentEnchants.TOUGHNESS_BOOST.get(), 5, 3))
                .add(createBookEntry(MoreEquipmentEnchants.MORE_PROTECTION.get(), 5, 3))
                .add(createBookEntry(MoreEquipmentEnchants.BLAST_PROTECTION.get(), 5, 3))
                .add(createBookEntry(MoreEquipmentEnchants.PROJECTILE_PROTECTION.get(), 5, 3))
                .add(createBookEntry(MoreEquipmentEnchants.FEATHER_FALLING.get(), 5, 3))
                .add(createBookEntry(MoreEquipmentEnchants.FIRE_PROTECTION.get(), 5, 3))
                .build();

        event.getTable().addPool(pool);
    }

    private LootPoolEntryContainer.Builder<?> createBookEntry(
            Enchantment enchantment, int level, int weight) {
        ItemStack book = EnchantedBookItem.createForEnchantment(
                new EnchantmentInstance(enchantment, level));
        CompoundTag tag = book.getTag().copy();

        return LootItem.lootTableItem(Items.ENCHANTED_BOOK)
                .setWeight(weight)
                .apply(SetNbtFunction.setTag(tag));
    }

    private int getTotalArmorEnchantmentLevel(Player player, Enchantment enchantment) {
        int total = 0;
        for (ItemStack stack : player.getArmorSlots()) {
            total += stack.getEnchantmentLevel(enchantment);
        }
        return total;
    }
}
