package com.example.crystalmod;

import java.util.EnumMap;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.EquipmentAssets;

public class ModMaterials {
    /** Items that can repair crystal gear (see data/crystalmod/tags/item/crystal_repair.json). */
    public static final TagKey<Item> CRYSTAL_REPAIR = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(CrystalMod.MODID, "crystal_repair"));

    // incorrect-blocks tag, durability, mining speed, attack damage bonus, enchantability, repair tag
    public static final ToolMaterial CRYSTAL_TOOL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1800, 8.0F, 3.5F, 18, CRYSTAL_REPAIR);

    public static final ResourceKey<EquipmentAsset> CRYSTAL_ASSET = ResourceKey.create(
            EquipmentAssets.ROOT_ID, ResourceLocation.fromNamespaceAndPath(CrystalMod.MODID, "crystal"));

    public static final ArmorMaterial CRYSTAL_ARMOR = new ArmorMaterial(
            40,     // durability multiplier: helmet 440, chestplate 640, leggings 600, boots 520 (diamond is 33)
            Util.make(new EnumMap<>(ArmorType.class), map -> {
                map.put(ArmorType.BOOTS, 3);
                map.put(ArmorType.LEGGINGS, 6);
                map.put(ArmorType.CHESTPLATE, 8);
                map.put(ArmorType.HELMET, 3);
                map.put(ArmorType.BODY, 11);
            }),
            15,
            SoundEvents.ARMOR_EQUIP_DIAMOND,
            2.0F,   // toughness
            0.0F,   // knockback resistance
            CRYSTAL_REPAIR,
            CRYSTAL_ASSET);
}
