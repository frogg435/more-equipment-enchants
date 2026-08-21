package com.example.moreequipmentenchants;

import com.example.moreequipmentenchants.enchantment.*;
import com.example.moreequipmentenchants.event.ModEvents;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(MoreEquipmentEnchants.MODID)
public class MoreEquipmentEnchants {

    public static final String MODID = "more_equipment_enchants";

    private static final DeferredRegister<Enchantment> ENCHANTMENTS =
            DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MODID);

    public static final RegistryObject<Enchantment> KNOCKBACK_PROTECTION =
            ENCHANTMENTS.register("knockback_protection", KnockbackProtectionEnchantment::new);

    public static final RegistryObject<Enchantment> FAST_ATTACK =
            ENCHANTMENTS.register("fast_attack", FastAttackEnchantment::new);

    public static final RegistryObject<Enchantment> TOUGHNESS_BOOST =
            ENCHANTMENTS.register("toughness_boost", ToughnessBoostEnchantment::new);

    public static final RegistryObject<Enchantment> MORE_PROTECTION =
            ENCHANTMENTS.register("more_protection", MoreProtectionEnchantment::new);

    public static final RegistryObject<Enchantment> BLAST_PROTECTION =
            ENCHANTMENTS.register("blast_protection", BlastProtectionEnchantment::new);

    public static final RegistryObject<Enchantment> PROJECTILE_PROTECTION =
            ENCHANTMENTS.register("projectile_protection", ProjectileProtectionEnchantment::new);

    public static final RegistryObject<Enchantment> FEATHER_FALLING =
            ENCHANTMENTS.register("feather_falling", FeatherFallingEnchantment::new);

    public static final RegistryObject<Enchantment> FIRE_PROTECTION =
            ENCHANTMENTS.register("fire_protection", FireProtectionEnchantment::new);

    public MoreEquipmentEnchants() {
        ENCHANTMENTS.register(FMLJavaModLoadingContext.get().getModEventBus());
        MinecraftForge.EVENT_BUS.register(new ModEvents());
    }
}
