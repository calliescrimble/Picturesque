package calliescrimble.picturesque.block;

import calliescrimble.picturesque.Picturesque;
import calliescrimble.picturesque.particle.ModParticles;
import calliescrimble.picturesque.world.tree.ModSaplingGenerators;
import net.fabricmc.fabric.api.item.v1.BlockTransformerHelper;
import net.fabricmc.fabric.api.object.builder.v1.block.type.BlockSetTypeBuilder;
import net.fabricmc.fabric.api.object.builder.v1.block.type.WoodTypeBuilder;
import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.features.CaveFeatures;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.*;
import net.minecraft.world.level.block.entity.BlockEntityTypes;
import net.minecraft.world.level.block.sounds.AmbientLeavesBlockSoundPlayer;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import java.util.function.Function;

public class ModBlocks {

    static BlockSetType ASPEN_BLOCK_SET_TYPE = BlockSetTypeBuilder.copyOf(BlockSetType.BIRCH).register(Picturesque.id("aspen"));
    static WoodType ASPEN_WOOD_TYPE = WoodTypeBuilder.copyOf(WoodType.BIRCH).register(Picturesque.id("aspen"), ASPEN_BLOCK_SET_TYPE);

    public static final Block ASPEN_PLANKS = registerBlock("aspen_planks",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_STAIRS = registerBlock("aspen_stairs",
            properties -> new StairBlock(ModBlocks.ASPEN_PLANKS.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_SLAB = registerBlock("aspen_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_BUTTON = registerBlock("aspen_button",
            properties -> new ButtonBlock(BlockSetType.BIRCH, 30, properties
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .noCollision()));
    public static final Block ASPEN_PRESSURE_PLATE = registerBlock("aspen_pressure_plate",
            properties -> new PressurePlateBlock(BlockSetType.BIRCH, properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)));
    public static final Block ASPEN_FENCE = registerBlock("aspen_fence",
            properties -> new FenceBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_FENCE_GATE = registerBlock("aspen_fence_gate",
            properties -> new FenceGateBlock(WoodType.BIRCH, properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_DOOR = registerBlock("aspen_door",
            properties -> new DoorBlock(BlockSetType.BIRCH, properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .noOcclusion()));
    public static final Block ASPEN_TRAPDOOR = registerBlock("aspen_trapdoor",
            properties -> new TrapDoorBlock(BlockSetType.BIRCH, properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()
                    .noOcclusion()));
    public static final Block ASPEN_LOG = registerBlock("aspen_log",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.SNOW)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_WOOD = registerBlock("aspen_wood",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.SNOW)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block STRIPPED_ASPEN_LOG = registerBlock("stripped_aspen_log",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block STRIPPED_ASPEN_WOOD = registerBlock("stripped_aspen_wood",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_LEAVES = registerBlock("aspen_leaves",
            properties -> new AspenLeavesBlock(0.01f, properties
                    .mapColor(MapColor.GOLD)
                    .strength(0.2f)
                    .randomTicks()
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating(Blocks::never)
                    .isViewBlocking((state, world, pos, box) -> false)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
                    .isRedstoneConductor(Blocks::never)));
    public static final Block ASPEN_SAPLING = registerBlock("aspen_sapling",
            properties -> new SaplingBlock(ModSaplingGenerators.ASPEN, properties
                    .mapColor(MapColor.GOLD)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block ASPEN_SAPLING_POT = registerBlockWithoutBlockItem("aspen_sapling_pot",
            properties -> new FlowerPotBlock(ModBlocks.ASPEN_SAPLING, properties
                    .instabreak()
                    .noOcclusion()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block ASPEN_SHELF = registerBlock("aspen_shelf",
            properties -> new ShelfBlock(properties
            .mapColor(MapColor.DIRT)
            .sound(SoundType.SHELF)
            .strength(2, 3)
            .ignitedByLava()));
    public static final Block ASPEN_SIGN = registerBlockWithoutBlockItem("aspen_sign",
            properties -> new StandingSignBlock(ASPEN_WOOD_TYPE, properties
            .mapColor(MapColor.DIRT)
            .forceSolidOn()
            .noCollision()
            .strength(1)
            .ignitedByLava()));
    public static final Block ASPEN_WALL_SIGN = registerBlockWithoutBlockItem("aspen_wall_sign",
            properties -> new WallSignBlock(ASPEN_WOOD_TYPE, properties
            .mapColor(MapColor.DIRT)
            .forceSolidOn()
            .noCollision()
            .strength(1)
            .overrideLootTable(ASPEN_SIGN.getLootTable())
            .ignitedByLava()));
    public static final Block ASPEN_HANGING_SIGN = registerBlockWithoutBlockItem("aspen_hanging_sign",
            properties -> new CeilingHangingSignBlock(ASPEN_WOOD_TYPE, properties
            .mapColor(MapColor.DIRT)
            .forceSolidOn()
            .noCollision()
            .strength(1)
            .ignitedByLava()));
    public static final Block ASPEN_WALL_HANGING_SIGN = registerBlockWithoutBlockItem("aspen_wall_hanging_sign",
            properties -> new WallHangingSignBlock(ASPEN_WOOD_TYPE, properties
            .mapColor(MapColor.DIRT)
            .forceSolidOn()
            .noCollision()
            .strength(1)
            .overrideLootTable(ASPEN_HANGING_SIGN.getLootTable())
            .ignitedByLava()));
    public static final Block OAK_HERRINGBONE = registerBlock("oak_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.WOOD)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block SPRUCE_HERRINGBONE = registerBlock("spruce_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.PODZOL)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block BIRCH_HERRINGBONE = registerBlock("birch_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block JUNGLE_HERRINGBONE = registerBlock("jungle_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ACACIA_HERRINGBONE = registerBlock("acacia_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block DARK_OAK_HERRINGBONE = registerBlock("dark_oak_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block MANGROVE_HERRINGBONE = registerBlock("mangrove_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_RED)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CHERRY_HERRINGBONE = registerBlock("cherry_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 3f)
                    .sound(SoundType.CHERRY_WOOD)
                    .ignitedByLava()));
    public static final Block PALE_OAK_HERRINGBONE = registerBlock("pale_oak_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.SNOW)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block BAMBOO_HERRINGBONE = registerBlock("bamboo_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(2f, 3f)
                    .sound(SoundType.BAMBOO_WOOD)
                    .ignitedByLava()));
    public static final Block CRIMSON_HERRINGBONE = registerBlock("crimson_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.CRIMSON_HYPHAE)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block WARPED_HERRINGBONE = registerBlock("warped_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_HERRINGBONE = registerBlock("aspen_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block POPLAR_HERRINGBONE = registerBlock("poplar_herringbone",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block OAK_MOSAIC = registerBlock("oak_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.WOOD)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block SPRUCE_MOSAIC = registerBlock("spruce_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.PODZOL)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block BIRCH_MOSAIC = registerBlock("birch_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.SAND)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block JUNGLE_MOSAIC = registerBlock("jungle_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ACACIA_MOSAIC = registerBlock("acacia_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block DARK_OAK_MOSAIC = registerBlock("dark_oak_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block MANGROVE_MOSAIC = registerBlock("mangrove_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_RED)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CHERRY_MOSAIC = registerBlock("cherry_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 3f)
                    .sound(SoundType.CHERRY_WOOD)
                    .ignitedByLava()));
    public static final Block PALE_OAK_MOSAIC = registerBlock("pale_oak_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.SNOW)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CRIMSON_MOSAIC = registerBlock("crimson_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.CRIMSON_HYPHAE)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block WARPED_MOSAIC = registerBlock("warped_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_MOSAIC = registerBlock("aspen_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block POPLAR_MOSAIC = registerBlock("poplar_mosaic",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block OAK_MOSAIC_SLAB = registerBlock("oak_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.WOOD)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block SPRUCE_MOSAIC_SLAB = registerBlock("spruce_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.PODZOL)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block BIRCH_MOSAIC_SLAB = registerBlock("birch_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SAND)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block JUNGLE_MOSAIC_SLAB = registerBlock("jungle_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ACACIA_MOSAIC_SLAB = registerBlock("acacia_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block DARK_OAK_MOSAIC_SLAB = registerBlock("dark_oak_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block MANGROVE_MOSAIC_SLAB = registerBlock("mangrove_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_RED)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CHERRY_MOSAIC_SLAB = registerBlock("cherry_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 3f)
                    .sound(SoundType.CHERRY_WOOD)
                    .ignitedByLava()));
    public static final Block PALE_OAK_MOSAIC_SLAB = registerBlock("pale_oak_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.SNOW)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CRIMSON_MOSAIC_SLAB = registerBlock("crimson_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.CRIMSON_HYPHAE)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block WARPED_MOSAIC_SLAB = registerBlock("warped_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_MOSAIC_SLAB = registerBlock("aspen_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block POPLAR_MOSAIC_SLAB = registerBlock("poplar_mosaic_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block OAK_MOSAIC_STAIRS = registerBlock("oak_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.OAK_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.WOOD)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block SPRUCE_MOSAIC_STAIRS = registerBlock("spruce_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.SPRUCE_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.PODZOL)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block BIRCH_MOSAIC_STAIRS = registerBlock("birch_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.BIRCH_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.SAND)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block JUNGLE_MOSAIC_STAIRS = registerBlock("jungle_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.JUNGLE_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block ACACIA_MOSAIC_STAIRS = registerBlock("acacia_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.ACACIA_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block DARK_OAK_MOSAIC_STAIRS = registerBlock("dark_oak_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.DARK_OAK_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BROWN)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block MANGROVE_MOSAIC_STAIRS = registerBlock("mangrove_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.MANGROVE_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_RED)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CHERRY_MOSAIC_STAIRS = registerBlock("cherry_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.CHERRY_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 3f)
                    .sound(SoundType.CHERRY_WOOD)
                    .ignitedByLava()));
    public static final Block PALE_OAK_MOSAIC_STAIRS = registerBlock("pale_oak_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.PALE_OAK_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.SNOW)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CRIMSON_MOSAIC_STAIRS = registerBlock("crimson_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.CRIMSON_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.CRIMSON_HYPHAE)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block WARPED_MOSAIC_STAIRS = registerBlock("warped_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.WARPED_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_CYAN)
                    .strength(2f, 3f)
                    .sound(SoundType.NETHER_WOOD)
                    .ignitedByLava()));
    public static final Block ASPEN_MOSAIC_STAIRS = registerBlock("aspen_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.ASPEN_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block POPLAR_MOSAIC_STAIRS = registerBlock("poplar_mosaic_stairs",
            properties -> new StairBlock(ModBlocks.POPLAR_MOSAIC.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_LIGHT_GRAY)
                    .strength(2f, 3f)
                    .sound(SoundType.WOOD)
                    .ignitedByLava()));
    public static final Block CALCITE_STAIRS = registerBlock("calcite_stairs",
            properties -> new StairBlock(Blocks.CALCITE.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_SLAB = registerBlock("calcite_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_WALL = registerBlock("calcite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_BRICKS = registerBlock("calcite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_BRICK_STAIRS = registerBlock("calcite_brick_stairs",
            properties -> new StairBlock(ModBlocks.CALCITE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_BRICK_SLAB = registerBlock("calcite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_BRICK_WALL = registerBlock("calcite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_TILES = registerBlock("calcite_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_TILE_STAIRS = registerBlock("calcite_tile_stairs",
            properties -> new StairBlock(ModBlocks.CALCITE_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_TILE_SLAB = registerBlock("calcite_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CALCITE_TILE_WALL = registerBlock("calcite_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block CHISELED_CALCITE_BRICKS = registerBlock("chiseled_calcite_bricks",
            properties -> new RotatedPillarBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.CALCITE)));
    public static final Block SMOOTH_BASALT_STAIRS = registerBlock("smooth_basalt_stairs",
            properties -> new StairBlock(Blocks.SMOOTH_BASALT.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block SMOOTH_BASALT_SLAB = registerBlock("smooth_basalt_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block SMOOTH_BASALT_WALL = registerBlock("smooth_basalt_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block SMOOTH_BASALT_BRICKS = registerBlock("smooth_basalt_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block SMOOTH_BASALT_BRICK_STAIRS = registerBlock("smooth_basalt_brick_stairs",
            properties -> new StairBlock(ModBlocks.SMOOTH_BASALT_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block SMOOTH_BASALT_BRICK_SLAB = registerBlock("smooth_basalt_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block SMOOTH_BASALT_BRICK_WALL = registerBlock("smooth_basalt_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_BLACK)
                    .strength(0.75f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.BASALT)));
    public static final Block POLISHED_GRANITE_WALL = registerBlock("polished_granite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_GRANITE_BRICKS = registerBlock("polished_granite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_GRANITE_BRICK_STAIRS = registerBlock("polished_granite_brick_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_GRANITE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_GRANITE_BRICK_SLAB = registerBlock("polished_granite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_GRANITE_BRICK_WALL = registerBlock("polished_granite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_DIORITE_WALL = registerBlock("polished_diorite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.WOOL)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_DIORITE_BRICKS = registerBlock("polished_diorite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.WOOL)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_DIORITE_BRICK_STAIRS = registerBlock("polished_diorite_brick_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_DIORITE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.WOOL)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_DIORITE_BRICK_SLAB = registerBlock("polished_diorite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.WOOL)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_DIORITE_BRICK_WALL = registerBlock("polished_diorite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.WOOL)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_ANDESITE_WALL = registerBlock("polished_andesite_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_ANDESITE_BRICKS = registerBlock("polished_andesite_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_ANDESITE_BRICK_STAIRS = registerBlock("polished_andesite_brick_stairs",
            properties -> new StairBlock(ModBlocks.POLISHED_ANDESITE_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_ANDESITE_BRICK_SLAB = registerBlock("polished_andesite_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block POLISHED_ANDESITE_BRICK_WALL = registerBlock("polished_andesite_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final Block STONE_WALL = registerBlock("stone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.STONE)
                    .strength(1.5f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block SMOOTH_SANDSTONE_WALL = registerBlock("smooth_sandstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.SAND)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block SMOOTH_RED_SANDSTONE_WALL = registerBlock("smooth_red_sandstone_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block SMOOTH_QUARTZ_WALL = registerBlock("smooth_quartz_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block QUARTZ_BRICK_STAIRS = registerBlock("quartz_brick_stairs",
            properties -> new StairBlock(Blocks.QUARTZ_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.8f, 0.8f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block QUARTZ_BRICK_SLAB = registerBlock("quartz_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block QUARTZ_BRICK_WALL = registerBlock("quartz_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PACKED_MUD_STAIRS = registerBlock("packed_mud_stairs",
            properties -> new StairBlock(Blocks.PACKED_MUD.defaultBlockState(), properties
                    .mapColor(MapColor.DIRT)
                    .strength(1f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.PACKED_MUD)));
    public static final Block PACKED_MUD_SLAB = registerBlock("packed_mud_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.PACKED_MUD)));
    public static final Block PACKED_MUD_WALL = registerBlock("packed_mud_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.DIRT)
                    .strength(1f, 3f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.PACKED_MUD)));

    public static final Block TERRACOTTA_BRICKS = registerBlock("terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_BRICKS = registerBlock("white_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICKS = registerBlock("light_gray_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_BRICKS = registerBlock("gray_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_BRICKS = registerBlock("black_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_BRICKS = registerBlock("brown_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_BRICKS = registerBlock("red_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_BRICKS = registerBlock("orange_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_BRICKS = registerBlock("yellow_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_BRICKS = registerBlock("lime_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_BRICKS = registerBlock("green_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_BRICKS = registerBlock("cyan_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICKS = registerBlock("light_blue_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_BRICKS = registerBlock("blue_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_BRICKS = registerBlock("purple_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_BRICKS = registerBlock("magenta_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_BRICKS = registerBlock("pink_terracotta_bricks",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_BRICK_STAIRS = registerBlock("terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_BRICK_SLAB = registerBlock("terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_BRICK_WALL = registerBlock("terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_BRICK_STAIRS = registerBlock("white_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.WHITE_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_BRICK_SLAB = registerBlock("white_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_BRICK_WALL = registerBlock("white_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS = registerBlock("light_gray_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_SLAB = registerBlock("light_gray_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_BRICK_WALL = registerBlock("light_gray_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_BRICK_STAIRS = registerBlock("gray_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.GRAY_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_BRICK_SLAB = registerBlock("gray_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_BRICK_WALL = registerBlock("gray_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_BRICK_STAIRS = registerBlock("black_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.BLACK_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_BRICK_SLAB = registerBlock("black_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_BRICK_WALL = registerBlock("black_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_BRICK_STAIRS = registerBlock("brown_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.BROWN_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_BRICK_SLAB = registerBlock("brown_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_BRICK_WALL = registerBlock("brown_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_BRICK_STAIRS = registerBlock("red_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.RED_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_BRICK_SLAB = registerBlock("red_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_BRICK_WALL = registerBlock("red_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_BRICK_STAIRS = registerBlock("orange_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.ORANGE_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_BRICK_SLAB = registerBlock("orange_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_BRICK_WALL = registerBlock("orange_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_BRICK_STAIRS = registerBlock("yellow_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.YELLOW_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_BRICK_SLAB = registerBlock("yellow_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_BRICK_WALL = registerBlock("yellow_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_BRICK_STAIRS = registerBlock("lime_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.LIME_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_BRICK_SLAB = registerBlock("lime_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_BRICK_WALL = registerBlock("lime_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_BRICK_STAIRS = registerBlock("green_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.GREEN_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_BRICK_SLAB = registerBlock("green_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_BRICK_WALL = registerBlock("green_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_BRICK_STAIRS = registerBlock("cyan_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.CYAN_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_BRICK_SLAB = registerBlock("cyan_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_BRICK_WALL = registerBlock("cyan_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICK_STAIRS = registerBlock("light_blue_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICK_SLAB = registerBlock("light_blue_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_BRICK_WALL = registerBlock("light_blue_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_BRICK_STAIRS = registerBlock("blue_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.BLUE_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_BRICK_SLAB = registerBlock("blue_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_BRICK_WALL = registerBlock("blue_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_BRICK_STAIRS = registerBlock("purple_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.PURPLE_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_BRICK_SLAB = registerBlock("purple_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_BRICK_WALL = registerBlock("purple_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_BRICK_STAIRS = registerBlock("magenta_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.MAGENTA_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_BRICK_SLAB = registerBlock("magenta_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_BRICK_WALL = registerBlock("magenta_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_BRICK_STAIRS = registerBlock("pink_terracotta_brick_stairs",
            properties -> new StairBlock(ModBlocks.PINK_TERRACOTTA_BRICKS.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_BRICK_SLAB = registerBlock("pink_terracotta_brick_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_BRICK_WALL = registerBlock("pink_terracotta_brick_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_TILES = registerBlock("terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_TILES = registerBlock("white_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_TILES = registerBlock("light_gray_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_TILES = registerBlock("gray_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_TILES = registerBlock("black_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_TILES = registerBlock("brown_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_TILES = registerBlock("red_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_TILES = registerBlock("orange_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_TILES = registerBlock("yellow_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_TILES = registerBlock("lime_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_TILES = registerBlock("green_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_TILES = registerBlock("cyan_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_TILES = registerBlock("light_blue_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_TILES = registerBlock("blue_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_TILES = registerBlock("purple_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_TILES = registerBlock("magenta_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_TILES = registerBlock("pink_terracotta_tiles",
            properties -> new Block(properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_TILE_STAIRS = registerBlock("terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_TILE_SLAB = registerBlock("terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block TERRACOTTA_TILE_WALL = registerBlock("terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_TILE_STAIRS = registerBlock("white_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.WHITE_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_TILE_SLAB = registerBlock("white_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block WHITE_TERRACOTTA_TILE_WALL = registerBlock("white_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_WHITE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_TILE_STAIRS = registerBlock("light_gray_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_TILE_SLAB = registerBlock("light_gray_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_GRAY_TERRACOTTA_TILE_WALL = registerBlock("light_gray_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_TILE_STAIRS = registerBlock("gray_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.GRAY_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_TILE_SLAB = registerBlock("gray_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GRAY_TERRACOTTA_TILE_WALL = registerBlock("gray_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GRAY)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_TILE_STAIRS = registerBlock("black_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.BLACK_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_TILE_SLAB = registerBlock("black_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLACK_TERRACOTTA_TILE_WALL = registerBlock("black_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLACK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_TILE_STAIRS = registerBlock("brown_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.BROWN_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_TILE_SLAB = registerBlock("brown_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BROWN_TERRACOTTA_TILE_WALL = registerBlock("brown_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BROWN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_TILE_STAIRS = registerBlock("red_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.RED_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_TILE_SLAB = registerBlock("red_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block RED_TERRACOTTA_TILE_WALL = registerBlock("red_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_RED)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_TILE_STAIRS = registerBlock("orange_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.ORANGE_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_TILE_SLAB = registerBlock("orange_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block ORANGE_TERRACOTTA_TILE_WALL = registerBlock("orange_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_ORANGE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_TILE_STAIRS = registerBlock("yellow_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.YELLOW_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_TILE_SLAB = registerBlock("yellow_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block YELLOW_TERRACOTTA_TILE_WALL = registerBlock("yellow_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_TILE_STAIRS = registerBlock("lime_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.LIME_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_TILE_SLAB = registerBlock("lime_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIME_TERRACOTTA_TILE_WALL = registerBlock("lime_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_TILE_STAIRS = registerBlock("green_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.GREEN_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_TILE_SLAB = registerBlock("green_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block GREEN_TERRACOTTA_TILE_WALL = registerBlock("green_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_GREEN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_TILE_STAIRS = registerBlock("cyan_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.CYAN_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_TILE_SLAB = registerBlock("cyan_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block CYAN_TERRACOTTA_TILE_WALL = registerBlock("cyan_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_CYAN)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_TILE_STAIRS = registerBlock("light_blue_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_TILE_SLAB = registerBlock("light_blue_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block LIGHT_BLUE_TERRACOTTA_TILE_WALL = registerBlock("light_blue_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_LIGHT_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_TILE_STAIRS = registerBlock("blue_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.BLUE_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_TILE_SLAB = registerBlock("blue_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block BLUE_TERRACOTTA_TILE_WALL = registerBlock("blue_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_BLUE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_TILE_STAIRS = registerBlock("purple_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.PURPLE_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_TILE_SLAB = registerBlock("purple_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PURPLE_TERRACOTTA_TILE_WALL = registerBlock("purple_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PURPLE)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_TILE_STAIRS = registerBlock("magenta_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.MAGENTA_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_TILE_SLAB = registerBlock("magenta_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block MAGENTA_TERRACOTTA_TILE_WALL = registerBlock("magenta_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_MAGENTA)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_TILE_STAIRS = registerBlock("pink_terracotta_tile_stairs",
            properties -> new StairBlock(ModBlocks.PINK_TERRACOTTA_TILES.defaultBlockState(), properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_TILE_SLAB = registerBlock("pink_terracotta_tile_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));
    public static final Block PINK_TERRACOTTA_TILE_WALL = registerBlock("pink_terracotta_tile_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.TERRACOTTA_PINK)
                    .strength(2f, 6f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.STONE)));

    public static final Block MARIGOLD = registerBlock("marigold",
            properties -> new FlowerBlock(MobEffects.FIRE_RESISTANCE, 3f, properties
                    .mapColor(MapColor.GOLD)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block MARIGOLD_POT = registerBlockWithoutBlockItem("marigold_pot",
           properties -> new FlowerPotBlock(ModBlocks.MARIGOLD, properties
                   .instabreak()
                   .noOcclusion()
                   .pushReaction(PushReaction.POPPED)));
    public static final Block VIOLET_HEATHER = registerBlock("violet_heather",
            properties -> new FlowerBlock(MobEffects.SPEED, 5f, properties
                    .mapColor(MapColor.CRIMSON_STEM)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block MAUVE_HEATHER = registerBlock("mauve_heather",
            properties -> new FlowerBlock(MobEffects.SPEED, 5f, properties
                    .mapColor(MapColor.ICE)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block WHITE_HEATHER = registerBlock("white_heather",
            properties -> new FlowerBlock(MobEffects.SPEED, 5f, properties
                    .mapColor(MapColor.SNOW)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block MOSS_SPROUTS = registerBlock("moss_sprouts",
            properties -> new BushBlock(properties
                    .mapColor(MapColor.COLOR_GREEN)
                    .noCollision()
                    .instabreak()
                    .sound(SoundType.GRASS)
                    .offsetType(BlockBehaviour.OffsetType.XZ)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block TUNDRA_MOSS = registerBlock("tundra_moss",
            properties -> new Block(properties
                    .mapColor(MapColor.CRIMSON_NYLIUM)
                    .strength(0.1f, 0.1f)
                    .sound(SoundType.MOSS)
                    .pushReaction(PushReaction.POPPED)));

    public static final Block AMETHYST_STAIRS = registerBlock("amethyst_stairs",
            properties -> new StairBlock(Blocks.AMETHYST_BLOCK.defaultBlockState(), properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)));
    public static final Block AMETHYST_SLAB = registerBlock("amethyst_slab",
            properties -> new SlabBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)));
    public static final Block AMETHYST_WALL = registerBlock("amethyst_wall",
            properties -> new WallBlock(properties
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(1.5f)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)));

    public static final Block WHITE_CHERRY_LEAVES = registerBlock("white_cherry_leaves",
            properties -> new UntintedParticleLeavesBlock(0.1f, ModParticles.WHITE_CHERRY_PETAL, AmbientLeavesBlockSoundPlayer.noAmbientSound(), properties
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.2f)
                    .randomTicks()
                    .sound(SoundType.CHERRY_LEAVES)
                    .noOcclusion()
                    .isValidSpawn(Blocks::ocelotOrParrot)
                    .isSuffocating(Blocks::never)
                    .isViewBlocking((state, world, pos, box) -> false)
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)
                    .isRedstoneConductor(Blocks::never)));
    public static final Block WHITE_CHERRY_SAPLING = registerBlock("white_cherry_sapling",
            properties -> new SaplingBlock(ModSaplingGenerators.WHITE_CHERRY, properties
                    .mapColor(MapColor.QUARTZ)
                    .noCollision()
                    .randomTicks()
                    .instabreak()
                    .sound(SoundType.CHERRY_SAPLING)
                    .pushReaction(PushReaction.POPPED)));
    public static final Block WHITE_CHERRY_SAPLING_POT = registerBlockWithoutBlockItem("white_cherry_sapling_pot",
            properties -> new FlowerPotBlock(ModBlocks.WHITE_CHERRY_SAPLING, properties
                    .instabreak()
                    .noOcclusion()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block OAK_LEAF_PILE = registerBlock("oak_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block SPRUCE_LEAF_PILE = registerBlock("spruce_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block BIRCH_LEAF_PILE = registerBlock("birch_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block ASPEN_LEAF_PILE = registerBlock("aspen_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.GOLD)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block JUNGLE_LEAF_PILE = registerBlock("jungle_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block ACACIA_LEAF_PILE = registerBlock("acacia_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block DARK_OAK_LEAF_PILE = registerBlock("dark_oak_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block MANGROVE_LEAF_PILE = registerBlock("mangrove_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block AZALEA_LEAF_PILE = registerBlock("azalea_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.AZALEA_LEAVES)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block FLOWERING_AZALEA_LEAF_PILE = registerBlock("flowering_azalea_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.FLOWERING_AZALEA)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block CHERRY_LEAF_PILE = registerBlock("cherry_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.COLOR_PINK)
                    .strength(0.2f)
                    .sound(SoundType.CHERRY_LEAVES)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block WHITE_CHERRY_LEAF_PILE = registerBlock("white_cherry_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.QUARTZ)
                    .strength(0.2f)
                    .sound(SoundType.CHERRY_LEAVES)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block PALE_OAK_LEAF_PILE = registerBlock("pale_oak_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.METAL)
                    .strength(0.2f)
                    .sound(SoundType.GRASS)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block RED_POPLAR_LEAF_PILE = registerBlock("red_poplar_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.COLOR_RED)
                    .strength(0.2f)
                    .sound(SoundType.POPLAR_LEAVES)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block ORANGE_POPLAR_LEAF_PILE = registerBlock("orange_poplar_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.COLOR_ORANGE)
                    .strength(0.2f)
                    .sound(SoundType.POPLAR_LEAVES)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block YELLOW_POPLAR_LEAF_PILE = registerBlock("yellow_poplar_leaf_pile",
            properties -> new CarpetBlock(properties
                    .mapColor(MapColor.COLOR_YELLOW)
                    .strength(0.2f)
                    .sound(SoundType.POPLAR_LEAVES)
                    .noOcclusion()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block IVY = registerBlock("ivy",
            properties -> new GlowLichenBlock(properties
                    .mapColor(MapColor.PLANT)
                    .strength(0.2f)
                    .sound(SoundType.AZALEA_LEAVES)
                    .noOcclusion()
                    .noCollision()
                    .ignitedByLava()
                    .pushReaction(PushReaction.POPPED)));
    public static final Block REDSTONE_LANTERN = registerBlock("redstone_lantern",
            properties -> new LanternBlock(properties
                    .mapColor(MapColor.METAL)
                    .strength(3.5f, 3.5f)
                    .sound(SoundType.LANTERN)
                    .pushReaction(PushReaction.POPPED)
                    .lightLevel(state -> 8)));
    public static final Block CALLIE_PLUSHIE = registerBlock("callie_plushie",
            properties -> new CalliePlushieBlock(properties
                    .mapColor(MapColor.DEEPSLATE)
                    .strength(0.8f, 0.8f)
                    .sound(SoundType.WOOL)
                    .noOcclusion()));
    public static final Block CYNTHIA_PLUSHIE = registerBlock("cynthia_plushie",
            properties -> new CynthiaPlushieBlock(properties
                    .mapColor(MapColor.TERRACOTTA_YELLOW)
                    .strength(0.8f, 0.8f)
                    .sound(SoundType.WOOL)
                    .noOcclusion()));

    public static ResourceKey<Block> getRK(Block block) {
        return BuiltInRegistries.BLOCK.getResourceKey(block).get();
    }

    private static Block registerBlockWithoutBlockItem(String name, Function<BlockBehaviour.Properties, Block> function) {
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Picturesque.MOD_ID, name),
                function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Picturesque.MOD_ID, name)))));
    }

    private static Block registerBlock(String name, Function<BlockBehaviour.Properties, Block> function) {
        Block toRegister = function.apply(BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(Picturesque.MOD_ID, name))));
        registerBlockItem(name, toRegister);
        return Registry.register(BuiltInRegistries.BLOCK, Identifier.fromNamespaceAndPath(Picturesque.MOD_ID, name), toRegister);
    }

    private static void registerBlockItem(String name, Block block) {
        Registry.register(BuiltInRegistries.ITEM, Identifier.fromNamespaceAndPath(Picturesque.MOD_ID, name),
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix()
                        .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(Picturesque.MOD_ID, name)))));
    }

    public static void initialize() {

        BlockTransformerHelper.registerStripping(ModBlocks.ASPEN_LOG, ModBlocks.STRIPPED_ASPEN_LOG);
        BlockTransformerHelper.registerStripping(ModBlocks.ASPEN_WOOD, ModBlocks.STRIPPED_ASPEN_WOOD);

        BlockEntityTypes.SHELF.addValidBlock(ModBlocks.ASPEN_SHELF);
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.ASPEN_SIGN);
        BlockEntityTypes.SIGN.addValidBlock(ModBlocks.ASPEN_WALL_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.ASPEN_HANGING_SIGN);
        BlockEntityTypes.HANGING_SIGN.addValidBlock(ModBlocks.ASPEN_WALL_HANGING_SIGN);

        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ASPEN_LOG, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.STRIPPED_ASPEN_WOOD, 5, 5);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_PLANKS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_FENCE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_FENCE_GATE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_LEAVES, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WHITE_CHERRY_LEAVES, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.OAK_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SPRUCE_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BIRCH_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.JUNGLE_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ACACIA_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DARK_OAK_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MANGROVE_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHERRY_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.WHITE_CHERRY_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PALE_OAK_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.RED_POPLAR_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ORANGE_POPLAR_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.YELLOW_POPLAR_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.AZALEA_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.FLOWERING_AZALEA_LEAF_PILE, 30, 60);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.IVY, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MOSS_SPROUTS, 15, 100);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.OAK_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SPRUCE_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BIRCH_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.JUNGLE_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ACACIA_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DARK_OAK_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MANGROVE_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHERRY_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PALE_OAK_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BAMBOO_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.POPLAR_HERRINGBONE, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.OAK_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SPRUCE_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BIRCH_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.JUNGLE_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ACACIA_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DARK_OAK_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MANGROVE_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHERRY_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PALE_OAK_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.POPLAR_MOSAIC, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.OAK_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SPRUCE_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BIRCH_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.JUNGLE_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ACACIA_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DARK_OAK_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MANGROVE_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHERRY_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PALE_OAK_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.POPLAR_MOSAIC_STAIRS, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.OAK_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.SPRUCE_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.BIRCH_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.JUNGLE_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ACACIA_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.DARK_OAK_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.MANGROVE_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.CHERRY_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.PALE_OAK_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.ASPEN_MOSAIC_SLAB, 5, 20);
        FlammableBlockRegistry.getDefaultInstance().add(ModBlocks.POPLAR_MOSAIC_SLAB, 5, 20);

    }
}
