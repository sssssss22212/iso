package com.decorativeblocks.init;

import com.decorativeblocks.BrazierBlock;
import com.decorativeblocks.AncientAltarBlock;
import com.decorativeblocks.DecorativeBlocks;
import net.minecraft.block.*;
import net.minecraft.block.material.Material;
import net.minecraftforge.fml.RegistryObject;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
        DeferredRegister.create(ForgeRegistries.BLOCKS, DecorativeBlocks.MOD_ID);

    // ── Existing 15 blocks ─────────────────────────────────────
    public static final RegistryObject<Block> MARBLE_COLUMN = BLOCKS.register("marble_column",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> MARBLE_TILES = BLOCKS.register("marble_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> ORNATE_TILES = BLOCKS.register("ornate_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> SANDSTONE_TILES = BLOCKS.register("sandstone_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> DARK_BRICKS = BLOCKS.register("dark_bricks",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> CARVED_STONE = BLOCKS.register("carved_stone",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> BLUE_CRYSTAL_GLASS = BLOCKS.register("blue_crystal_glass",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> RED_CRYSTAL_GLASS = BLOCKS.register("red_crystal_glass",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> PURPLE_CRYSTAL_GLASS = BLOCKS.register("purple_crystal_glass",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> GOLDEN_CRYSTAL_GLASS = BLOCKS.register("golden_crystal_glass",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> STEEL_BLOCK = BLOCKS.register("steel_block",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> COPPER_PLATING = BLOCKS.register("copper_plating",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> INDUSTRIAL_GRATE = BLOCKS.register("industrial_grate",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(2.0f,6.0f).sound(SoundType.METAL).noOcclusion()));
    public static final RegistryObject<Block> RUSTED_IRON = BLOCKS.register("rusted_iron",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> POLISHED_STEEL = BLOCKS.register("polished_steel",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));

    // ── New 30 blocks ──────────────────────────────────────────
    public static final RegistryObject<Block> GRANITE_TILES = BLOCKS.register("granite_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> OBSIDIAN_TILES = BLOCKS.register("obsidian_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(50.0f,1200.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> MOSSY_DARK_BRICKS = BLOCKS.register("mossy_dark_bricks",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> CRACKED_CARVED_STONE = BLOCKS.register("cracked_carved_stone",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> GILDED_STONE = BLOCKS.register("gilded_stone",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> VOID_STONE = BLOCKS.register("void_stone",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> BONE_TILES = BLOCKS.register("bone_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> ENDER_TILES = BLOCKS.register("ender_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> STAINED_MARBLE_RED = BLOCKS.register("stained_marble_red",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> STAINED_MARBLE_BLUE = BLOCKS.register("stained_marble_blue",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> MOSSY_COBBLESTONE_BRICKS = BLOCKS.register("mossy_cobblestone_bricks",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> SHADOW_STONE = BLOCKS.register("shadow_stone",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> BRONZE_BLOCK = BLOCKS.register("bronze_block",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> TITANIUM_BLOCK = BLOCKS.register("titanium_block",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> CORRODED_COPPER = BLOCKS.register("corroded_copper",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> COPPER_TILES = BLOCKS.register("copper_tiles",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(3.0f,8.0f).sound(SoundType.METAL)));
    public static final RegistryObject<Block> STEEL_BARS = BLOCKS.register("steel_bars",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(2.0f,6.0f).sound(SoundType.METAL).noOcclusion()));
    public static final RegistryObject<Block> IRON_GATE = BLOCKS.register("iron_gate",
        () -> new Block(AbstractBlock.Properties.of(Material.METAL).strength(2.0f,6.0f).sound(SoundType.METAL).noOcclusion()));
    public static final RegistryObject<Block> REINFORCED_GLASS = BLOCKS.register("reinforced_glass",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> FROSTED_GLASS = BLOCKS.register("frosted_glass",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> NEON_BLUE = BLOCKS.register("neon_blue",
        () -> new Block(AbstractBlock.Properties.of(Material.GLASS).strength(0.5f,2.0f).sound(SoundType.GLASS).noOcclusion().lightLevel(s->15)));
    public static final RegistryObject<Block> NEON_RED = BLOCKS.register("neon_red",
        () -> new Block(AbstractBlock.Properties.of(Material.GLASS).strength(0.5f,2.0f).sound(SoundType.GLASS).noOcclusion().lightLevel(s->15)));
    public static final RegistryObject<Block> NEON_GREEN = BLOCKS.register("neon_green",
        () -> new Block(AbstractBlock.Properties.of(Material.GLASS).strength(0.5f,2.0f).sound(SoundType.GLASS).noOcclusion().lightLevel(s->15)));
    public static final RegistryObject<Block> NEON_YELLOW = BLOCKS.register("neon_yellow",
        () -> new Block(AbstractBlock.Properties.of(Material.GLASS).strength(0.5f,2.0f).sound(SoundType.GLASS).noOcclusion().lightLevel(s->15)));
    public static final RegistryObject<Block> CRYSTAL_PILLAR = BLOCKS.register("crystal_pillar",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
    public static final RegistryObject<Block> ANCIENT_PILLAR = BLOCKS.register("ancient_pillar",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> ANCIENT_ALTAR = BLOCKS.register("ancient_altar",
        () -> new AncientAltarBlock(AbstractBlock.Properties.of(Material.STONE).strength(3.0f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> BRAZIER = BLOCKS.register("brazier",
        () -> new BrazierBlock(AbstractBlock.Properties.of(Material.METAL).strength(2.0f,6.0f).sound(SoundType.METAL).lightLevel(s->s.getValue(BrazierBlock.LIT)?14:0)));
    public static final RegistryObject<Block> PEDESTAL = BLOCKS.register("pedestal",
        () -> new Block(AbstractBlock.Properties.of(Material.STONE).strength(1.5f,6.0f).sound(SoundType.STONE)));
    public static final RegistryObject<Block> MAGIC_LANTERN = BLOCKS.register("magic_lantern",
        () -> new GlassBlock(AbstractBlock.Properties.of(Material.GLASS).strength(0.3f).sound(SoundType.GLASS).noOcclusion()));
}
