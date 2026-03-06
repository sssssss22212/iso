package com.decorativeblocks.init;

import com.decorativeblocks.DecorativeBlocks;
import com.decorativeblocks.ModCreativeTab;
import com.decorativeblocks.ModItemTier;
import com.decorativeblocks.init.CrystalWandItem;
import net.minecraft.block.Block;
import net.minecraft.item.*;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
        DeferredRegister.create(ForgeRegistries.ITEMS, DecorativeBlocks.MOD_ID);

    // ── Block items ───────────────────────────────────────────
    public static final RegistryObject<Item> MARBLE_COLUMN         = block("marble_column",         ModBlocks.MARBLE_COLUMN);
    public static final RegistryObject<Item> MARBLE_TILES          = block("marble_tiles",          ModBlocks.MARBLE_TILES);
    public static final RegistryObject<Item> ORNATE_TILES          = block("ornate_tiles",          ModBlocks.ORNATE_TILES);
    public static final RegistryObject<Item> SANDSTONE_TILES       = block("sandstone_tiles",       ModBlocks.SANDSTONE_TILES);
    public static final RegistryObject<Item> DARK_BRICKS           = block("dark_bricks",           ModBlocks.DARK_BRICKS);
    public static final RegistryObject<Item> CARVED_STONE          = block("carved_stone",          ModBlocks.CARVED_STONE);
    public static final RegistryObject<Item> BLUE_CRYSTAL_GLASS    = block("blue_crystal_glass",    ModBlocks.BLUE_CRYSTAL_GLASS);
    public static final RegistryObject<Item> RED_CRYSTAL_GLASS     = block("red_crystal_glass",     ModBlocks.RED_CRYSTAL_GLASS);
    public static final RegistryObject<Item> PURPLE_CRYSTAL_GLASS  = block("purple_crystal_glass",  ModBlocks.PURPLE_CRYSTAL_GLASS);
    public static final RegistryObject<Item> GOLDEN_CRYSTAL_GLASS  = block("golden_crystal_glass",  ModBlocks.GOLDEN_CRYSTAL_GLASS);
    public static final RegistryObject<Item> STEEL_BLOCK           = block("steel_block",           ModBlocks.STEEL_BLOCK);
    public static final RegistryObject<Item> COPPER_PLATING        = block("copper_plating",        ModBlocks.COPPER_PLATING);
    public static final RegistryObject<Item> INDUSTRIAL_GRATE      = block("industrial_grate",      ModBlocks.INDUSTRIAL_GRATE);
    public static final RegistryObject<Item> RUSTED_IRON           = block("rusted_iron",           ModBlocks.RUSTED_IRON);
    public static final RegistryObject<Item> POLISHED_STEEL        = block("polished_steel",        ModBlocks.POLISHED_STEEL);
    public static final RegistryObject<Item> GRANITE_TILES         = block("granite_tiles",         ModBlocks.GRANITE_TILES);
    public static final RegistryObject<Item> OBSIDIAN_TILES        = block("obsidian_tiles",        ModBlocks.OBSIDIAN_TILES);
    public static final RegistryObject<Item> MOSSY_DARK_BRICKS     = block("mossy_dark_bricks",     ModBlocks.MOSSY_DARK_BRICKS);
    public static final RegistryObject<Item> CRACKED_CARVED_STONE  = block("cracked_carved_stone",  ModBlocks.CRACKED_CARVED_STONE);
    public static final RegistryObject<Item> GILDED_STONE          = block("gilded_stone",          ModBlocks.GILDED_STONE);
    public static final RegistryObject<Item> VOID_STONE            = block("void_stone",            ModBlocks.VOID_STONE);
    public static final RegistryObject<Item> BONE_TILES            = block("bone_tiles",            ModBlocks.BONE_TILES);
    public static final RegistryObject<Item> ENDER_TILES           = block("ender_tiles",           ModBlocks.ENDER_TILES);
    public static final RegistryObject<Item> STAINED_MARBLE_RED    = block("stained_marble_red",    ModBlocks.STAINED_MARBLE_RED);
    public static final RegistryObject<Item> STAINED_MARBLE_BLUE   = block("stained_marble_blue",   ModBlocks.STAINED_MARBLE_BLUE);
    public static final RegistryObject<Item> MOSSY_COBBLESTONE_BRICKS= block("mossy_cobblestone_bricks",ModBlocks.MOSSY_COBBLESTONE_BRICKS);
    public static final RegistryObject<Item> SHADOW_STONE          = block("shadow_stone",          ModBlocks.SHADOW_STONE);
    public static final RegistryObject<Item> BRONZE_BLOCK          = block("bronze_block",          ModBlocks.BRONZE_BLOCK);
    public static final RegistryObject<Item> TITANIUM_BLOCK        = block("titanium_block",        ModBlocks.TITANIUM_BLOCK);
    public static final RegistryObject<Item> CORRODED_COPPER       = block("corroded_copper",       ModBlocks.CORRODED_COPPER);
    public static final RegistryObject<Item> COPPER_TILES          = block("copper_tiles",          ModBlocks.COPPER_TILES);
    public static final RegistryObject<Item> STEEL_BARS            = block("steel_bars",            ModBlocks.STEEL_BARS);
    public static final RegistryObject<Item> IRON_GATE             = block("iron_gate",             ModBlocks.IRON_GATE);
    public static final RegistryObject<Item> REINFORCED_GLASS      = block("reinforced_glass",      ModBlocks.REINFORCED_GLASS);
    public static final RegistryObject<Item> FROSTED_GLASS         = block("frosted_glass",         ModBlocks.FROSTED_GLASS);
    public static final RegistryObject<Item> NEON_BLUE             = block("neon_blue",             ModBlocks.NEON_BLUE);
    public static final RegistryObject<Item> NEON_RED              = block("neon_red",              ModBlocks.NEON_RED);
    public static final RegistryObject<Item> NEON_GREEN            = block("neon_green",            ModBlocks.NEON_GREEN);
    public static final RegistryObject<Item> NEON_YELLOW           = block("neon_yellow",           ModBlocks.NEON_YELLOW);
    public static final RegistryObject<Item> CRYSTAL_PILLAR        = block("crystal_pillar",        ModBlocks.CRYSTAL_PILLAR);
    public static final RegistryObject<Item> ANCIENT_PILLAR        = block("ancient_pillar",        ModBlocks.ANCIENT_PILLAR);
    public static final RegistryObject<Item> ANCIENT_ALTAR         = block("ancient_altar",         ModBlocks.ANCIENT_ALTAR);
    public static final RegistryObject<Item> BRAZIER               = block("brazier",               ModBlocks.BRAZIER);
    public static final RegistryObject<Item> PEDESTAL              = block("pedestal",              ModBlocks.PEDESTAL);
    public static final RegistryObject<Item> MAGIC_LANTERN         = block("magic_lantern",         ModBlocks.MAGIC_LANTERN);

    // ── Standalone items ──────────────────────────────────────
    public static final RegistryObject<Item> STEEL_INGOT          = item("steel_ingot");
    public static final RegistryObject<Item> BRONZE_INGOT         = item("bronze_ingot");
    public static final RegistryObject<Item> COPPER_INGOT         = item("copper_ingot");
    public static final RegistryObject<Item> TITANIUM_SHARD       = item("titanium_shard");
    public static final RegistryObject<Item> CRYSTAL_SHARD_BLUE   = item("crystal_shard_blue");
    public static final RegistryObject<Item> CRYSTAL_SHARD_RED    = item("crystal_shard_red");
    public static final RegistryObject<Item> CRYSTAL_SHARD_PURPLE = item("crystal_shard_purple");
    public static final RegistryObject<Item> CRYSTAL_SHARD_GOLDEN = item("crystal_shard_golden");
    public static final RegistryObject<Item> MARBLE_CHUNK         = item("marble_chunk");
    public static final RegistryObject<Item> ANCIENT_FRAGMENT     = item("ancient_fragment");
    public static final RegistryObject<Item> VOID_ESSENCE         = item("void_essence");

    public static final RegistryObject<Item> BRONZE_SWORD =
        ITEMS.register("bronze_sword", () ->
            new SwordItem(ModItemTier.BRONZE, 3, -2.4f,
                new Item.Properties().tab(ModCreativeTab.TAB)));

    public static final RegistryObject<Item> CRYSTAL_WAND =
        ITEMS.register("crystal_wand", () ->
            new CrystalWandItem(new Item.Properties().tab(ModCreativeTab.TAB).durability(128)));

    // helpers
    private static RegistryObject<Item> block(String name, RegistryObject<Block> b) {
        return ITEMS.register(name, () ->
            new BlockItem(b.get(), new Item.Properties().tab(ModCreativeTab.TAB)));
    }
    private static RegistryObject<Item> item(String name) {
        return ITEMS.register(name, () ->
            new Item(new Item.Properties().tab(ModCreativeTab.TAB)));
    }
}
