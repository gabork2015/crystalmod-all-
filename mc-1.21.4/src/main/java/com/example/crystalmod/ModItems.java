package com.example.crystalmod;

import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, CrystalMod.MODID);

    /** In 1.21.2 every Item.Properties must carry its registry key. */
    private static Item.Properties props(String name) {
        return new Item.Properties().setId(
                ResourceKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(CrystalMod.MODID, name)));
    }

    // ---- Materials
    public static final RegistryObject<Item> CRYSTAL = ITEMS.register("crystal",
            () -> new Item(props("crystal")));

    public static final RegistryObject<Item> CRYSTAL_BALL = ITEMS.register("crystal_ball",
            () -> new CrystalBallItem(props("crystal_ball").stacksTo(16).rarity(Rarity.RARE)
                    .component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true)));

    // ---- Block items
    public static final RegistryObject<Item> CRYSTAL_BLOCK = ITEMS.register("crystal_block",
            () -> new BlockItem(ModBlocks.CRYSTAL_BLOCK.get(), props("crystal_block").useBlockDescriptionPrefix()));
    public static final RegistryObject<Item> CRYSTAL_ORE = ITEMS.register("crystal_ore",
            () -> new BlockItem(ModBlocks.CRYSTAL_ORE.get(), props("crystal_ore").useBlockDescriptionPrefix()));

    // ---- Tools
    public static final RegistryObject<Item> CRYSTAL_SWORD = ITEMS.register("crystal_sword",
            () -> new CrystalSwordItem(ModMaterials.CRYSTAL_TOOL, 3.0F, -2.4F, props("crystal_sword")));
    public static final RegistryObject<Item> CRYSTAL_PICKAXE = ITEMS.register("crystal_pickaxe",
            () -> new PickaxeItem(ModMaterials.CRYSTAL_TOOL, 1.0F, -2.8F, props("crystal_pickaxe")));
    public static final RegistryObject<Item> CRYSTAL_AXE = ITEMS.register("crystal_axe",
            () -> new AxeItem(ModMaterials.CRYSTAL_TOOL, 5.0F, -3.0F, props("crystal_axe")));
    public static final RegistryObject<Item> CRYSTAL_SHOVEL = ITEMS.register("crystal_shovel",
            () -> new ShovelItem(ModMaterials.CRYSTAL_TOOL, 1.5F, -3.0F, props("crystal_shovel")));
    public static final RegistryObject<Item> CRYSTAL_HOE = ITEMS.register("crystal_hoe",
            () -> new HoeItem(ModMaterials.CRYSTAL_TOOL, -3.0F, 0.0F, props("crystal_hoe")));

    // ---- Armor
    public static final RegistryObject<Item> CRYSTAL_HELMET = ITEMS.register("crystal_helmet",
            () -> new ArmorItem(ModMaterials.CRYSTAL_ARMOR, ArmorType.HELMET, props("crystal_helmet")));
    public static final RegistryObject<Item> CRYSTAL_CHESTPLATE = ITEMS.register("crystal_chestplate",
            () -> new ArmorItem(ModMaterials.CRYSTAL_ARMOR, ArmorType.CHESTPLATE, props("crystal_chestplate")));
    public static final RegistryObject<Item> CRYSTAL_LEGGINGS = ITEMS.register("crystal_leggings",
            () -> new ArmorItem(ModMaterials.CRYSTAL_ARMOR, ArmorType.LEGGINGS, props("crystal_leggings")));
    public static final RegistryObject<Item> CRYSTAL_BOOTS = ITEMS.register("crystal_boots",
            () -> new ArmorItem(ModMaterials.CRYSTAL_ARMOR, ArmorType.BOOTS, props("crystal_boots")));
}
