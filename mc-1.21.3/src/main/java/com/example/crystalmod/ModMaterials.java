package com.example.crystalmod;

import java.lang.reflect.RecordComponent;
import java.util.EnumMap;
import java.util.Map;

import net.minecraft.Util;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.equipment.ArmorMaterial;
import net.minecraft.world.item.equipment.ArmorMaterials;
import net.minecraft.world.item.equipment.ArmorType;

public class ModMaterials {
    /** Items that can repair crystal gear (see data/crystalmod/tags/item/crystal_repair.json). */
    public static final TagKey<Item> CRYSTAL_REPAIR = TagKey.create(Registries.ITEM,
            ResourceLocation.fromNamespaceAndPath(CrystalMod.MODID, "crystal_repair"));

    // incorrect-blocks tag, durability, mining speed, attack damage bonus, enchantability, repair tag
    public static final ToolMaterial CRYSTAL_TOOL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL, 1800, 8.0F, 3.5F, 18, CRYSTAL_REPAIR);

    public static final ArmorMaterial CRYSTAL_ARMOR = makeArmor();

    /**
     * Builds the armor material. The last field (the worn-model id) is copied from diamond armor
     * through reflection, so it works whatever that field is called in this Minecraft version.
     */
    private static ArmorMaterial makeArmor() {
        try {
            RecordComponent[] parts = ArmorMaterial.class.getRecordComponents();
            Object modelId = parts[parts.length - 1].getAccessor().invoke(ArmorMaterials.DIAMOND);
            Class<?>[] types = new Class<?>[parts.length];
            for (int i = 0; i < parts.length; i++) {
                types[i] = parts[i].getType();
            }
            Map<ArmorType, Integer> defense = Util.make(new EnumMap<>(ArmorType.class), map -> {
                map.put(ArmorType.BOOTS, 3);
                map.put(ArmorType.LEGGINGS, 6);
                map.put(ArmorType.CHESTPLATE, 8);
                map.put(ArmorType.HELMET, 3);
                map.put(ArmorType.BODY, 11);
            });
            return ArmorMaterial.class.getDeclaredConstructor(types).newInstance(
                    37, defense, 15, SoundEvents.ARMOR_EQUIP_DIAMOND, 2.0F, 0.0F, CRYSTAL_REPAIR, modelId);
        } catch (ReflectiveOperationException e) {
            throw new RuntimeException("Could not create crystal armor material", e);
        }
    }
}
