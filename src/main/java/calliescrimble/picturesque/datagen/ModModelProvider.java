package calliescrimble.picturesque.datagen;

import calliescrimble.picturesque.block.ModBlocks;
import calliescrimble.picturesque.item.ModItems;
import net.fabricmc.fabric.api.client.datagen.v1.provider.FabricModelProvider;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.data.BlockFamilies;
import net.minecraft.data.BlockFamily;
import net.minecraft.world.level.block.Blocks;

public class ModModelProvider extends FabricModelProvider {

    public static final BlockFamily ASPEN_BLOCK_FAMILY = BlockFamilies.familyBuilder(ModBlocks.ASPEN_PLANKS)
            .log(ModBlocks.ASPEN_LOG)
            .strippedLog(ModBlocks.STRIPPED_ASPEN_LOG)
            .button(ModBlocks.ASPEN_BUTTON)
            .fence(ModBlocks.ASPEN_FENCE)
            .fenceGate(ModBlocks.ASPEN_FENCE_GATE)
            .hangingSign(ModBlocks.ASPEN_HANGING_SIGN, ModBlocks.ASPEN_WALL_HANGING_SIGN)
            .pressurePlate(ModBlocks.ASPEN_PRESSURE_PLATE)
            .sign(ModBlocks.ASPEN_SIGN, ModBlocks.ASPEN_WALL_SIGN)
            .slab(ModBlocks.ASPEN_SLAB)
            .stairs(ModBlocks.ASPEN_STAIRS)
            .door(ModBlocks.ASPEN_DOOR)
            .trapdoor(ModBlocks.ASPEN_TRAPDOOR)
            .recipeGroupPrefix("wooden")
            .recipeUnlockedBy("has_planks")
            .getFamily();

    public ModModelProvider(FabricPackOutput output) {super(output);}


    @Override
    public void generateBlockStateModels(BlockModelGenerators blockStateModelGenerator) {
        BlockModelGenerators.BlockFamilyProvider calcitePool = blockStateModelGenerator.family(Blocks.CALCITE);
        BlockModelGenerators.BlockFamilyProvider basaltPool = blockStateModelGenerator.family(Blocks.SMOOTH_BASALT);
        BlockModelGenerators.BlockFamilyProvider calciteBrickPool = blockStateModelGenerator.family(ModBlocks.CALCITE_BRICKS);
        BlockModelGenerators.BlockFamilyProvider calciteTilePool = blockStateModelGenerator.family(ModBlocks.CALCITE_TILES);
        BlockModelGenerators.BlockFamilyProvider basaltBrickPool = blockStateModelGenerator.family(ModBlocks.SMOOTH_BASALT_BRICKS);
        BlockModelGenerators.BlockFamilyProvider granitePool = blockStateModelGenerator.family(Blocks.POLISHED_GRANITE);
        BlockModelGenerators.BlockFamilyProvider dioritePool = blockStateModelGenerator.family(Blocks.POLISHED_DIORITE);
        BlockModelGenerators.BlockFamilyProvider andesitePool = blockStateModelGenerator.family(Blocks.POLISHED_ANDESITE);
        BlockModelGenerators.BlockFamilyProvider graniteBrickPool = blockStateModelGenerator.family(ModBlocks.POLISHED_GRANITE_BRICKS);
        BlockModelGenerators.BlockFamilyProvider dioriteBrickPool = blockStateModelGenerator.family(ModBlocks.POLISHED_DIORITE_BRICKS);
        BlockModelGenerators.BlockFamilyProvider andesiteBrickPool = blockStateModelGenerator.family(ModBlocks.POLISHED_ANDESITE_BRICKS);
        BlockModelGenerators.BlockFamilyProvider amethystPool = blockStateModelGenerator.family(Blocks.AMETHYST_BLOCK);
        BlockModelGenerators.BlockFamilyProvider smoothSandstonePool = blockStateModelGenerator.family(Blocks.SMOOTH_SANDSTONE);
        BlockModelGenerators.BlockFamilyProvider smoothRedSandstonePool = blockStateModelGenerator.family(Blocks.SMOOTH_RED_SANDSTONE);
        BlockModelGenerators.BlockFamilyProvider smoothQuartzPool = blockStateModelGenerator.family(Blocks.SMOOTH_QUARTZ);
        BlockModelGenerators.BlockFamilyProvider stonePool = blockStateModelGenerator.family(Blocks.STONE);
        BlockModelGenerators.BlockFamilyProvider packedMudPool = blockStateModelGenerator.family(Blocks.PACKED_MUD);
        BlockModelGenerators.BlockFamilyProvider quartzBrickPool = blockStateModelGenerator.family(Blocks.QUARTZ_BRICKS);

        BlockModelGenerators.BlockFamilyProvider oakMosaicPool = blockStateModelGenerator.family(ModBlocks.OAK_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider spruceMosaicPool = blockStateModelGenerator.family(ModBlocks.SPRUCE_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider birchMosaicPool = blockStateModelGenerator.family(ModBlocks.BIRCH_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider jungleMosaicPool = blockStateModelGenerator.family(ModBlocks.JUNGLE_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider acaciaMosaicPool = blockStateModelGenerator.family(ModBlocks.ACACIA_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider darkOakMosaicPool = blockStateModelGenerator.family(ModBlocks.DARK_OAK_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider mangroveMosaicPool = blockStateModelGenerator.family(ModBlocks.MANGROVE_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider cherryMosaicPool = blockStateModelGenerator.family(ModBlocks.CHERRY_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider paleOakMosaicPool = blockStateModelGenerator.family(ModBlocks.PALE_OAK_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider crimsonMosaicPool = blockStateModelGenerator.family(ModBlocks.CRIMSON_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider warpedMosaicPool = blockStateModelGenerator.family(ModBlocks.WARPED_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider aspenMosaicPool = blockStateModelGenerator.family(ModBlocks.ASPEN_MOSAIC);
        BlockModelGenerators.BlockFamilyProvider poplarMosaicPool = blockStateModelGenerator.family(ModBlocks.POPLAR_MOSAIC);

        blockStateModelGenerator.family(ASPEN_BLOCK_FAMILY.getBaseBlock()).generateFor(ASPEN_BLOCK_FAMILY);
        blockStateModelGenerator.woodProvider(ModBlocks.ASPEN_LOG).logWithHorizontal(ModBlocks.ASPEN_LOG).wood(ModBlocks.ASPEN_WOOD);
        blockStateModelGenerator.woodProvider(ModBlocks.STRIPPED_ASPEN_LOG).logWithHorizontal(ModBlocks.STRIPPED_ASPEN_LOG).wood(ModBlocks.STRIPPED_ASPEN_WOOD);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.ASPEN_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.WHITE_CHERRY_LEAVES, TexturedModel.LEAVES);
        blockStateModelGenerator.createShelf(ModBlocks.ASPEN_SHELF, ModBlocks.STRIPPED_ASPEN_LOG);

        blockStateModelGenerator.createTrivialCube(ModBlocks.OAK_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.SPRUCE_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.BIRCH_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.JUNGLE_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.ACACIA_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.DARK_OAK_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.MANGROVE_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.CHERRY_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.PALE_OAK_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.BAMBOO_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.CRIMSON_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.WARPED_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.ASPEN_HERRINGBONE);
        blockStateModelGenerator.createTrivialCube(ModBlocks.POPLAR_HERRINGBONE);

        oakMosaicPool.stairs(ModBlocks.OAK_MOSAIC_STAIRS);
        oakMosaicPool.slab(ModBlocks.OAK_MOSAIC_SLAB);
        spruceMosaicPool.stairs(ModBlocks.SPRUCE_MOSAIC_STAIRS);
        spruceMosaicPool.slab(ModBlocks.SPRUCE_MOSAIC_SLAB);
        birchMosaicPool.stairs(ModBlocks.BIRCH_MOSAIC_STAIRS);
        birchMosaicPool.slab(ModBlocks.BIRCH_MOSAIC_SLAB);
        jungleMosaicPool.stairs(ModBlocks.JUNGLE_MOSAIC_STAIRS);
        jungleMosaicPool.slab(ModBlocks.JUNGLE_MOSAIC_SLAB);
        acaciaMosaicPool.stairs(ModBlocks.ACACIA_MOSAIC_STAIRS);
        acaciaMosaicPool.slab(ModBlocks.ACACIA_MOSAIC_SLAB);
        darkOakMosaicPool.stairs(ModBlocks.DARK_OAK_MOSAIC_STAIRS);
        darkOakMosaicPool.slab(ModBlocks.DARK_OAK_MOSAIC_SLAB);
        mangroveMosaicPool.stairs(ModBlocks.MANGROVE_MOSAIC_STAIRS);
        mangroveMosaicPool.slab(ModBlocks.MANGROVE_MOSAIC_SLAB);
        cherryMosaicPool.stairs(ModBlocks.CHERRY_MOSAIC_STAIRS);
        cherryMosaicPool.slab(ModBlocks.CHERRY_MOSAIC_SLAB);
        paleOakMosaicPool.stairs(ModBlocks.PALE_OAK_MOSAIC_STAIRS);
        paleOakMosaicPool.slab(ModBlocks.PALE_OAK_MOSAIC_SLAB);
        crimsonMosaicPool.stairs(ModBlocks.CRIMSON_MOSAIC_STAIRS);
        crimsonMosaicPool.slab(ModBlocks.CRIMSON_MOSAIC_SLAB);
        warpedMosaicPool.stairs(ModBlocks.WARPED_MOSAIC_STAIRS);
        warpedMosaicPool.slab(ModBlocks.WARPED_MOSAIC_SLAB);
        aspenMosaicPool.stairs(ModBlocks.ASPEN_MOSAIC_STAIRS);
        aspenMosaicPool.slab(ModBlocks.ASPEN_MOSAIC_SLAB);
        poplarMosaicPool.stairs(ModBlocks.POPLAR_MOSAIC_STAIRS);
        poplarMosaicPool.slab(ModBlocks.POPLAR_MOSAIC_SLAB);
        calcitePool.stairs(ModBlocks.CALCITE_STAIRS);
        calcitePool.slab(ModBlocks.CALCITE_SLAB);
        calcitePool.wall(ModBlocks.CALCITE_WALL);
        basaltPool.stairs(ModBlocks.SMOOTH_BASALT_STAIRS);
        basaltPool.slab(ModBlocks.SMOOTH_BASALT_SLAB);
        basaltPool.wall(ModBlocks.SMOOTH_BASALT_WALL);
        calciteBrickPool.stairs(ModBlocks.CALCITE_BRICK_STAIRS);
        calciteBrickPool.slab(ModBlocks.CALCITE_BRICK_SLAB);
        calciteBrickPool.wall(ModBlocks.CALCITE_BRICK_WALL);
        calciteTilePool.stairs(ModBlocks.CALCITE_TILE_STAIRS);
        calciteTilePool.slab(ModBlocks.CALCITE_TILE_SLAB);
        calciteTilePool.wall(ModBlocks.CALCITE_TILE_WALL);
        basaltBrickPool.stairs(ModBlocks.SMOOTH_BASALT_BRICK_STAIRS);
        basaltBrickPool.slab(ModBlocks.SMOOTH_BASALT_BRICK_SLAB);
        basaltBrickPool.wall(ModBlocks.SMOOTH_BASALT_BRICK_WALL);
        granitePool.wall(ModBlocks.POLISHED_GRANITE_WALL);
        dioritePool.wall(ModBlocks.POLISHED_DIORITE_WALL);
        andesitePool.wall(ModBlocks.POLISHED_ANDESITE_WALL);
        graniteBrickPool.stairs(ModBlocks.POLISHED_GRANITE_BRICK_STAIRS);
        graniteBrickPool.slab(ModBlocks.POLISHED_GRANITE_BRICK_SLAB);
        graniteBrickPool.wall(ModBlocks.POLISHED_GRANITE_BRICK_WALL);
        dioriteBrickPool.stairs(ModBlocks.POLISHED_DIORITE_BRICK_STAIRS);
        dioriteBrickPool.slab(ModBlocks.POLISHED_DIORITE_BRICK_SLAB);
        dioriteBrickPool.wall(ModBlocks.POLISHED_DIORITE_BRICK_WALL);
        andesiteBrickPool.stairs(ModBlocks.POLISHED_ANDESITE_BRICK_STAIRS);
        andesiteBrickPool.slab(ModBlocks.POLISHED_ANDESITE_BRICK_SLAB);
        andesiteBrickPool.wall(ModBlocks.POLISHED_ANDESITE_BRICK_WALL);
        smoothSandstonePool.wall(ModBlocks.SMOOTH_SANDSTONE_WALL);
        smoothRedSandstonePool.wall(ModBlocks.SMOOTH_RED_SANDSTONE_WALL);
        smoothQuartzPool.wall(ModBlocks.SMOOTH_QUARTZ_WALL);
        stonePool.wall(ModBlocks.STONE_WALL);
        quartzBrickPool.stairs(ModBlocks.QUARTZ_BRICK_STAIRS);
        quartzBrickPool.slab(ModBlocks.QUARTZ_BRICK_SLAB);
        quartzBrickPool.wall(ModBlocks.QUARTZ_BRICK_WALL);
        packedMudPool.stairs(ModBlocks.PACKED_MUD_STAIRS);
        packedMudPool.slab(ModBlocks.PACKED_MUD_SLAB);
        packedMudPool.wall(ModBlocks.PACKED_MUD_WALL);
        amethystPool.stairs(ModBlocks.AMETHYST_STAIRS);
        amethystPool.slab(ModBlocks.AMETHYST_SLAB);
        amethystPool.wall(ModBlocks.AMETHYST_WALL);

        blockStateModelGenerator.createTrivialCube(ModBlocks.TUNDRA_MOSS);

        BlockModelGenerators.BlockFamilyProvider terracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.TERRACOTTA_BRICKS);
        terracottaBrickPool.stairs(ModBlocks.TERRACOTTA_BRICK_STAIRS);
        terracottaBrickPool.slab(ModBlocks.TERRACOTTA_BRICK_SLAB);
        terracottaBrickPool.wall(ModBlocks.TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider whiteTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.WHITE_TERRACOTTA_BRICKS);
        whiteTerracottaBrickPool.stairs(ModBlocks.WHITE_TERRACOTTA_BRICK_STAIRS);
        whiteTerracottaBrickPool.slab(ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB);
        whiteTerracottaBrickPool.wall(ModBlocks.WHITE_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider lightGrayTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
        lightGrayTerracottaBrickPool.stairs(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS);
        lightGrayTerracottaBrickPool.slab(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB);
        lightGrayTerracottaBrickPool.wall(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider grayTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.GRAY_TERRACOTTA_BRICKS);
        grayTerracottaBrickPool.stairs(ModBlocks.GRAY_TERRACOTTA_BRICK_STAIRS);
        grayTerracottaBrickPool.slab(ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB);
        grayTerracottaBrickPool.wall(ModBlocks.GRAY_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider blackTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.BLACK_TERRACOTTA_BRICKS);
        blackTerracottaBrickPool.stairs(ModBlocks.BLACK_TERRACOTTA_BRICK_STAIRS);
        blackTerracottaBrickPool.slab(ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB);
        blackTerracottaBrickPool.wall(ModBlocks.BLACK_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider brownTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.BROWN_TERRACOTTA_BRICKS);
        brownTerracottaBrickPool.stairs(ModBlocks.BROWN_TERRACOTTA_BRICK_STAIRS);
        brownTerracottaBrickPool.slab(ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB);
        brownTerracottaBrickPool.wall(ModBlocks.BROWN_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider redTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.RED_TERRACOTTA_BRICKS);
        redTerracottaBrickPool.stairs(ModBlocks.RED_TERRACOTTA_BRICK_STAIRS);
        redTerracottaBrickPool.slab(ModBlocks.RED_TERRACOTTA_BRICK_SLAB);
        redTerracottaBrickPool.wall(ModBlocks.RED_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider orangeTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.ORANGE_TERRACOTTA_BRICKS);
        orangeTerracottaBrickPool.stairs(ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIRS);
        orangeTerracottaBrickPool.slab(ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB);
        orangeTerracottaBrickPool.wall(ModBlocks.ORANGE_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider yellowTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.YELLOW_TERRACOTTA_BRICKS);
        yellowTerracottaBrickPool.stairs(ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIRS);
        yellowTerracottaBrickPool.slab(ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB);
        yellowTerracottaBrickPool.wall(ModBlocks.YELLOW_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider limeTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.LIME_TERRACOTTA_BRICKS);
        limeTerracottaBrickPool.stairs(ModBlocks.LIME_TERRACOTTA_BRICK_STAIRS);
        limeTerracottaBrickPool.slab(ModBlocks.LIME_TERRACOTTA_BRICK_SLAB);
        limeTerracottaBrickPool.wall(ModBlocks.LIME_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider greenTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.GREEN_TERRACOTTA_BRICKS);
        greenTerracottaBrickPool.stairs(ModBlocks.GREEN_TERRACOTTA_BRICK_STAIRS);
        greenTerracottaBrickPool.slab(ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB);
        greenTerracottaBrickPool.wall(ModBlocks.GREEN_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider cyanTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.CYAN_TERRACOTTA_BRICKS);
        cyanTerracottaBrickPool.stairs(ModBlocks.CYAN_TERRACOTTA_BRICK_STAIRS);
        cyanTerracottaBrickPool.slab(ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB);
        cyanTerracottaBrickPool.wall(ModBlocks.CYAN_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider lightBlueTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
        lightBlueTerracottaBrickPool.stairs(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIRS);
        lightBlueTerracottaBrickPool.slab(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB);
        lightBlueTerracottaBrickPool.wall(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider blueTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.BLUE_TERRACOTTA_BRICKS);
        blueTerracottaBrickPool.stairs(ModBlocks.BLUE_TERRACOTTA_BRICK_STAIRS);
        blueTerracottaBrickPool.slab(ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB);
        blueTerracottaBrickPool.wall(ModBlocks.BLUE_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider purpleTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.PURPLE_TERRACOTTA_BRICKS);
        purpleTerracottaBrickPool.stairs(ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIRS);
        purpleTerracottaBrickPool.slab(ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB);
        purpleTerracottaBrickPool.wall(ModBlocks.PURPLE_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider magentaTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
        magentaTerracottaBrickPool.stairs(ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIRS);
        magentaTerracottaBrickPool.slab(ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB);
        magentaTerracottaBrickPool.wall(ModBlocks.MAGENTA_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider pinkTerracottaBrickPool =
                blockStateModelGenerator.family(ModBlocks.PINK_TERRACOTTA_BRICKS);
        pinkTerracottaBrickPool.stairs(ModBlocks.PINK_TERRACOTTA_BRICK_STAIRS);
        pinkTerracottaBrickPool.slab(ModBlocks.PINK_TERRACOTTA_BRICK_SLAB);
        pinkTerracottaBrickPool.wall(ModBlocks.PINK_TERRACOTTA_BRICK_WALL);
        BlockModelGenerators.BlockFamilyProvider terracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.TERRACOTTA_TILES);
        terracottaTilePool.stairs(ModBlocks.TERRACOTTA_TILE_STAIRS);
        terracottaTilePool.slab(ModBlocks.TERRACOTTA_TILE_SLAB);
        terracottaTilePool.wall(ModBlocks.TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider whiteTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.WHITE_TERRACOTTA_TILES);
        whiteTerracottaTilePool.stairs(ModBlocks.WHITE_TERRACOTTA_TILE_STAIRS);
        whiteTerracottaTilePool.slab(ModBlocks.WHITE_TERRACOTTA_TILE_SLAB);
        whiteTerracottaTilePool.wall(ModBlocks.WHITE_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider lightGrayTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES);
        lightGrayTerracottaTilePool.stairs(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_STAIRS);
        lightGrayTerracottaTilePool.slab(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_SLAB);
        lightGrayTerracottaTilePool.wall(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider grayTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.GRAY_TERRACOTTA_TILES);
        grayTerracottaTilePool.stairs(ModBlocks.GRAY_TERRACOTTA_TILE_STAIRS);
        grayTerracottaTilePool.slab(ModBlocks.GRAY_TERRACOTTA_TILE_SLAB);
        grayTerracottaTilePool.wall(ModBlocks.GRAY_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider blackTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.BLACK_TERRACOTTA_TILES);
        blackTerracottaTilePool.stairs(ModBlocks.BLACK_TERRACOTTA_TILE_STAIRS);
        blackTerracottaTilePool.slab(ModBlocks.BLACK_TERRACOTTA_TILE_SLAB);
        blackTerracottaTilePool.wall(ModBlocks.BLACK_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider brownTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.BROWN_TERRACOTTA_TILES);
        brownTerracottaTilePool.stairs(ModBlocks.BROWN_TERRACOTTA_TILE_STAIRS);
        brownTerracottaTilePool.slab(ModBlocks.BROWN_TERRACOTTA_TILE_SLAB);
        brownTerracottaTilePool.wall(ModBlocks.BROWN_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider redTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.RED_TERRACOTTA_TILES);
        redTerracottaTilePool.stairs(ModBlocks.RED_TERRACOTTA_TILE_STAIRS);
        redTerracottaTilePool.slab(ModBlocks.RED_TERRACOTTA_TILE_SLAB);
        redTerracottaTilePool.wall(ModBlocks.RED_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider orangeTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.ORANGE_TERRACOTTA_TILES);
        orangeTerracottaTilePool.stairs(ModBlocks.ORANGE_TERRACOTTA_TILE_STAIRS);
        orangeTerracottaTilePool.slab(ModBlocks.ORANGE_TERRACOTTA_TILE_SLAB);
        orangeTerracottaTilePool.wall(ModBlocks.ORANGE_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider yellowTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.YELLOW_TERRACOTTA_TILES);
        yellowTerracottaTilePool.stairs(ModBlocks.YELLOW_TERRACOTTA_TILE_STAIRS);
        yellowTerracottaTilePool.slab(ModBlocks.YELLOW_TERRACOTTA_TILE_SLAB);
        yellowTerracottaTilePool.wall(ModBlocks.YELLOW_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider limeTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.LIME_TERRACOTTA_TILES);
        limeTerracottaTilePool.stairs(ModBlocks.LIME_TERRACOTTA_TILE_STAIRS);
        limeTerracottaTilePool.slab(ModBlocks.LIME_TERRACOTTA_TILE_SLAB);
        limeTerracottaTilePool.wall(ModBlocks.LIME_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider greenTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.GREEN_TERRACOTTA_TILES);
        greenTerracottaTilePool.stairs(ModBlocks.GREEN_TERRACOTTA_TILE_STAIRS);
        greenTerracottaTilePool.slab(ModBlocks.GREEN_TERRACOTTA_TILE_SLAB);
        greenTerracottaTilePool.wall(ModBlocks.GREEN_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider cyanTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.CYAN_TERRACOTTA_TILES);
        cyanTerracottaTilePool.stairs(ModBlocks.CYAN_TERRACOTTA_TILE_STAIRS);
        cyanTerracottaTilePool.slab(ModBlocks.CYAN_TERRACOTTA_TILE_SLAB);
        cyanTerracottaTilePool.wall(ModBlocks.CYAN_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider lightBlueTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES);
        lightBlueTerracottaTilePool.stairs(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_STAIRS);
        lightBlueTerracottaTilePool.slab(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_SLAB);
        lightBlueTerracottaTilePool.wall(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider blueTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.BLUE_TERRACOTTA_TILES);
        blueTerracottaTilePool.stairs(ModBlocks.BLUE_TERRACOTTA_TILE_STAIRS);
        blueTerracottaTilePool.slab(ModBlocks.BLUE_TERRACOTTA_TILE_SLAB);
        blueTerracottaTilePool.wall(ModBlocks.BLUE_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider purpleTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.PURPLE_TERRACOTTA_TILES);
        purpleTerracottaTilePool.stairs(ModBlocks.PURPLE_TERRACOTTA_TILE_STAIRS);
        purpleTerracottaTilePool.slab(ModBlocks.PURPLE_TERRACOTTA_TILE_SLAB);
        purpleTerracottaTilePool.wall(ModBlocks.PURPLE_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider magentaTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.MAGENTA_TERRACOTTA_TILES);
        magentaTerracottaTilePool.stairs(ModBlocks.MAGENTA_TERRACOTTA_TILE_STAIRS);
        magentaTerracottaTilePool.slab(ModBlocks.MAGENTA_TERRACOTTA_TILE_SLAB);
        magentaTerracottaTilePool.wall(ModBlocks.MAGENTA_TERRACOTTA_TILE_WALL);
        BlockModelGenerators.BlockFamilyProvider pinkTerracottaTilePool =
                blockStateModelGenerator.family(ModBlocks.PINK_TERRACOTTA_TILES);
        pinkTerracottaTilePool.stairs(ModBlocks.PINK_TERRACOTTA_TILE_STAIRS);
        pinkTerracottaTilePool.slab(ModBlocks.PINK_TERRACOTTA_TILE_SLAB);
        pinkTerracottaTilePool.wall(ModBlocks.PINK_TERRACOTTA_TILE_WALL);

        blockStateModelGenerator.createPlant(ModBlocks.ASPEN_SAPLING, ModBlocks.ASPEN_SAPLING_POT, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createPlant(ModBlocks.WHITE_CHERRY_SAPLING, ModBlocks.WHITE_CHERRY_SAPLING_POT, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createPlant(ModBlocks.MARIGOLD, ModBlocks.MARIGOLD_POT, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createCrossBlock(ModBlocks.VIOLET_HEATHER, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createCrossBlock(ModBlocks.MAUVE_HEATHER, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createCrossBlock(ModBlocks.WHITE_HEATHER, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createCrossBlock(ModBlocks.MOSS_SPROUTS, BlockModelGenerators.PlantType.NOT_TINTED);
        blockStateModelGenerator.createLantern(ModBlocks.REDSTONE_LANTERN);
        blockStateModelGenerator.createNonTemplateHorizontalBlock(ModBlocks.CALLIE_PLUSHIE);
        blockStateModelGenerator.createNonTemplateHorizontalBlock(ModBlocks.CYNTHIA_PLUSHIE);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.CHISELED_CALCITE_BRICKS, TexturedModel.COLUMN_ALT);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.ASPEN_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.AZALEA_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.FLOWERING_AZALEA_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.CHERRY_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.WHITE_CHERRY_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.PALE_OAK_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.RED_POPLAR_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.ORANGE_POPLAR_LEAF_PILE, TexturedModel.CARPET);
        blockStateModelGenerator.createTrivialBlock(ModBlocks.YELLOW_POPLAR_LEAF_PILE, TexturedModel.CARPET);

    }

    @Override
    public void generateItemModels(ItemModelGenerators itemModelGenerator) {

        itemModelGenerator.generateFlatItem(ModBlocks.ASPEN_SAPLING.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModBlocks.WHITE_CHERRY_SAPLING.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModBlocks.MARIGOLD.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModBlocks.VIOLET_HEATHER.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModBlocks.MAUVE_HEATHER.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModBlocks.WHITE_HEATHER.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModBlocks.MOSS_SPROUTS.asItem(), ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.ASPEN_BOAT, ModelTemplates.FLAT_ITEM);
        itemModelGenerator.generateFlatItem(ModItems.ASPEN_CHEST_BOAT, ModelTemplates.FLAT_ITEM);

    }
}