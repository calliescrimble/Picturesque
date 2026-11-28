package calliescrimble.picturesque.datagen;

import calliescrimble.picturesque.block.ModBlocks;
import calliescrimble.picturesque.item.ModItems;
import calliescrimble.picturesque.item.ModTags;
import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Blocks;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends FabricRecipeProvider {
    public ModRecipeProvider(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registriesFuture) {
        super(output, registriesFuture);
    }

    @Override
    protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, BootstrapContext<Recipe<?>> recipes, BootstrapContext<Advancement> advancements) {
        return new RecipeProvider(recipes, advancements) {
            @Override
            public void buildRecipes() {

                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALLIE_PLUSHIE, Blocks.WOOL.gray());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYNTHIA_PLUSHIE, Blocks.WOOL.yellow());

                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_STAIRS, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_SLAB, Blocks.CALCITE, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_WALL, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICKS, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_STAIRS, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_STAIRS, ModBlocks.CALCITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_SLAB, Blocks.CALCITE, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_SLAB, ModBlocks.CALCITE_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_WALL, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_WALL, ModBlocks.CALCITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILES, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_STAIRS, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_STAIRS, ModBlocks.CALCITE_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_SLAB, Blocks.CALCITE, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_SLAB, ModBlocks.CALCITE_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_WALL, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_WALL, ModBlocks.CALCITE_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CHISELED_CALCITE_BRICKS, Blocks.CALCITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CHISELED_CALCITE_BRICKS, ModBlocks.CALCITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICKS, Blocks.SMOOTH_BASALT);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_STAIRS, Blocks.SMOOTH_BASALT);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_STAIRS, ModBlocks.SMOOTH_BASALT_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_SLAB, Blocks.SMOOTH_BASALT, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_SLAB, ModBlocks.SMOOTH_BASALT_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_WALL, Blocks.SMOOTH_BASALT);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_WALL, ModBlocks.SMOOTH_BASALT_BRICKS);

                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_WALL, Blocks.GRANITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_WALL, Blocks.POLISHED_GRANITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICKS, Blocks.GRANITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_STAIRS, Blocks.GRANITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_STAIRS, ModBlocks.POLISHED_GRANITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_SLAB, Blocks.GRANITE, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_SLAB, ModBlocks.POLISHED_GRANITE_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_WALL, Blocks.GRANITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_WALL, ModBlocks.POLISHED_GRANITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_WALL, Blocks.DIORITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_WALL, Blocks.POLISHED_DIORITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICKS, Blocks.DIORITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_STAIRS, Blocks.DIORITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_STAIRS, ModBlocks.POLISHED_DIORITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_SLAB, Blocks.DIORITE, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_SLAB, ModBlocks.POLISHED_DIORITE_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_WALL, Blocks.DIORITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_WALL, ModBlocks.POLISHED_DIORITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_WALL, Blocks.ANDESITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_WALL, Blocks.POLISHED_ANDESITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICKS, Blocks.ANDESITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_STAIRS, Blocks.ANDESITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_STAIRS, ModBlocks.POLISHED_ANDESITE_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_SLAB, Blocks.ANDESITE, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_SLAB, ModBlocks.POLISHED_ANDESITE_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_WALL, Blocks.ANDESITE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_WALL, ModBlocks.POLISHED_ANDESITE_BRICKS);

                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_SANDSTONE_WALL, Blocks.SMOOTH_SANDSTONE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_RED_SANDSTONE_WALL, Blocks.SMOOTH_RED_SANDSTONE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.STONE_WALL, Blocks.STONE);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.SMOOTH_QUARTZ_WALL, Blocks.SMOOTH_QUARTZ);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_STAIRS, Blocks.QUARTZ_BLOCK);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_STAIRS, Blocks.QUARTZ_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_SLAB, Blocks.QUARTZ_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_SLAB, Blocks.QUARTZ_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_WALL, Blocks.QUARTZ_BLOCK);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_WALL, Blocks.QUARTZ_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PACKED_MUD_STAIRS, Blocks.PACKED_MUD);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PACKED_MUD_SLAB, Blocks.PACKED_MUD, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PACKED_MUD_WALL, Blocks.PACKED_MUD);

                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICKS, Blocks.TERRACOTTA);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.white());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.lightGray());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.gray());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.black());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.brown());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.red());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.orange());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.yellow());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.lime());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.green());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.cyan());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.lightBlue());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.blue());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.purple());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.magenta());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICKS, Blocks.DYED_TERRACOTTA.pink());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILES, Blocks.TERRACOTTA);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.white());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.lightGray());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.gray());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.black());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.brown());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.red());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.orange());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.yellow());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.lime());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.green());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.cyan());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.lightBlue());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.blue());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.purple());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.magenta());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILES, Blocks.DYED_TERRACOTTA.pink());
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILES, ModBlocks.TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILES, ModBlocks.WHITE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILES, ModBlocks.GRAY_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILES, ModBlocks.BLACK_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILES, ModBlocks.BROWN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILES, ModBlocks.RED_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILES, ModBlocks.ORANGE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILES, ModBlocks.YELLOW_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILES, ModBlocks.LIME_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILES, ModBlocks.GREEN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILES, ModBlocks.CYAN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILES, ModBlocks.BLUE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILES, ModBlocks.PURPLE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILES, ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILES, ModBlocks.PINK_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICK_STAIRS, ModBlocks.TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICK_SLAB, ModBlocks.TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICK_WALL, ModBlocks.TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICK_STAIRS, ModBlocks.WHITE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB, ModBlocks.WHITE_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICK_WALL, ModBlocks.WHITE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_WALL, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICK_STAIRS, ModBlocks.GRAY_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB, ModBlocks.GRAY_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICK_WALL, ModBlocks.GRAY_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICK_STAIRS, ModBlocks.BLACK_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB, ModBlocks.BLACK_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICK_WALL, ModBlocks.BLACK_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICK_STAIRS, ModBlocks.BROWN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB, ModBlocks.BROWN_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICK_WALL, ModBlocks.BROWN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICK_STAIRS, ModBlocks.RED_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICK_SLAB, ModBlocks.RED_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICK_WALL, ModBlocks.RED_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIRS, ModBlocks.ORANGE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB, ModBlocks.ORANGE_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICK_WALL, ModBlocks.ORANGE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIRS, ModBlocks.YELLOW_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB, ModBlocks.YELLOW_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICK_WALL, ModBlocks.YELLOW_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICK_STAIRS, ModBlocks.LIME_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICK_SLAB, ModBlocks.LIME_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICK_WALL, ModBlocks.LIME_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICK_STAIRS, ModBlocks.GREEN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB, ModBlocks.GREEN_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICK_WALL, ModBlocks.GREEN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICK_STAIRS, ModBlocks.CYAN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB, ModBlocks.CYAN_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICK_WALL, ModBlocks.CYAN_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIRS, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_WALL, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICK_STAIRS, ModBlocks.BLUE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB, ModBlocks.BLUE_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICK_WALL, ModBlocks.BLUE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIRS, ModBlocks.PURPLE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB, ModBlocks.PURPLE_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICK_WALL, ModBlocks.PURPLE_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIRS, ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB, ModBlocks.MAGENTA_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICK_WALL, ModBlocks.MAGENTA_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICK_STAIRS, ModBlocks.PINK_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICK_SLAB, ModBlocks.PINK_TERRACOTTA_BRICKS, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICK_WALL, ModBlocks.PINK_TERRACOTTA_BRICKS);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILE_STAIRS, ModBlocks.TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILE_SLAB, ModBlocks.TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILE_WALL, ModBlocks.TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILE_STAIRS, ModBlocks.WHITE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILE_SLAB, ModBlocks.WHITE_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILE_WALL, ModBlocks.WHITE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_STAIRS, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_SLAB, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_WALL, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILE_STAIRS, ModBlocks.GRAY_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILE_SLAB, ModBlocks.GRAY_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILE_WALL, ModBlocks.GRAY_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILE_STAIRS, ModBlocks.BLACK_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILE_SLAB, ModBlocks.BLACK_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILE_WALL, ModBlocks.BLACK_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILE_STAIRS, ModBlocks.BROWN_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILE_SLAB, ModBlocks.BROWN_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILE_WALL, ModBlocks.BROWN_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILE_STAIRS, ModBlocks.RED_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILE_SLAB, ModBlocks.RED_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILE_WALL, ModBlocks.RED_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILE_STAIRS, ModBlocks.ORANGE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILE_SLAB, ModBlocks.ORANGE_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILE_WALL, ModBlocks.ORANGE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILE_STAIRS, ModBlocks.YELLOW_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILE_SLAB, ModBlocks.YELLOW_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILE_WALL, ModBlocks.YELLOW_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILE_STAIRS, ModBlocks.LIME_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILE_SLAB, ModBlocks.LIME_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILE_WALL, ModBlocks.LIME_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILE_STAIRS, ModBlocks.GREEN_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILE_SLAB, ModBlocks.GREEN_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILE_WALL, ModBlocks.GREEN_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILE_STAIRS, ModBlocks.CYAN_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILE_SLAB, ModBlocks.CYAN_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILE_WALL, ModBlocks.CYAN_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_STAIRS, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_SLAB, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_WALL, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILE_STAIRS, ModBlocks.BLUE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILE_SLAB, ModBlocks.BLUE_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILE_WALL, ModBlocks.BLUE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILE_STAIRS, ModBlocks.PURPLE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILE_SLAB, ModBlocks.PURPLE_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILE_WALL, ModBlocks.PURPLE_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILE_STAIRS, ModBlocks.MAGENTA_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILE_SLAB, ModBlocks.MAGENTA_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILE_WALL, ModBlocks.MAGENTA_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILE_STAIRS, ModBlocks.PINK_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILE_SLAB, ModBlocks.PINK_TERRACOTTA_TILES, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILE_WALL, ModBlocks.PINK_TERRACOTTA_TILES);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.AMETHYST_STAIRS, Blocks.AMETHYST_BLOCK);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.AMETHYST_SLAB, Blocks.AMETHYST_BLOCK, 2);
                stonecutterResultFromBase(RecipeCategory.MISC, ModBlocks.AMETHYST_WALL, Blocks.AMETHYST_BLOCK);

                shapeless(RecipeCategory.MISC, Blocks.OAK_SAPLING)
                        .requires(Blocks.OAK_LEAVES)
                        .unlockedBy(getHasName(Blocks.OAK_LEAVES), has(Blocks.OAK_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.SPRUCE_SAPLING)
                        .requires(Blocks.SPRUCE_LEAVES)
                        .unlockedBy(getHasName(Blocks.SPRUCE_LEAVES), has(Blocks.SPRUCE_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.BIRCH_SAPLING)
                        .requires(Blocks.BIRCH_LEAVES)
                        .unlockedBy(getHasName(Blocks.BIRCH_LEAVES), has(Blocks.BIRCH_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModBlocks.ASPEN_SAPLING)
                        .requires(ModBlocks.ASPEN_LEAVES)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_LEAVES), has(ModBlocks.ASPEN_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.JUNGLE_SAPLING)
                        .requires(Blocks.JUNGLE_LEAVES)
                        .unlockedBy(getHasName(Blocks.JUNGLE_LEAVES), has(Blocks.JUNGLE_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.ACACIA_SAPLING)
                        .requires(Blocks.ACACIA_LEAVES)
                        .unlockedBy(getHasName(Blocks.ACACIA_LEAVES), has(Blocks.ACACIA_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.DARK_OAK_SAPLING)
                        .requires(Blocks.DARK_OAK_LEAVES)
                        .unlockedBy(getHasName(Blocks.DARK_OAK_LEAVES), has(Blocks.DARK_OAK_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.MANGROVE_PROPAGULE)
                        .requires(Blocks.MANGROVE_LEAVES)
                        .unlockedBy(getHasName(Blocks.MANGROVE_LEAVES), has(Blocks.MANGROVE_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.CHERRY_SAPLING)
                        .requires(Blocks.CHERRY_LEAVES)
                        .unlockedBy(getHasName(Blocks.CHERRY_LEAVES), has(Blocks.CHERRY_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModBlocks.WHITE_CHERRY_SAPLING)
                        .requires(ModBlocks.WHITE_CHERRY_LEAVES)
                        .unlockedBy(getHasName(ModBlocks.WHITE_CHERRY_LEAVES), has(ModBlocks.WHITE_CHERRY_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.PALE_OAK_SAPLING)
                        .requires(Blocks.PALE_OAK_LEAVES)
                        .unlockedBy(getHasName(Blocks.PALE_OAK_LEAVES), has(Blocks.PALE_OAK_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.POPLAR_SAPLING)
                        .requires(ModTags.Items.POPLAR_LEAVES)
                        .unlockedBy(getHasName(Blocks.RED_POPLAR_LEAVES), has(Blocks.RED_POPLAR_LEAVES))
                        .unlockedBy(getHasName(Blocks.ORANGE_POPLAR_LEAVES), has(Blocks.ORANGE_POPLAR_LEAVES))
                        .unlockedBy(getHasName(Blocks.YELLOW_POPLAR_LEAVES), has(Blocks.YELLOW_POPLAR_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.AZALEA)
                        .requires(Blocks.AZALEA_LEAVES)
                        .unlockedBy(getHasName(Blocks.AZALEA_LEAVES), has(Blocks.AZALEA_LEAVES))
                        .save(output);
                shapeless(RecipeCategory.MISC, Blocks.FLOWERING_AZALEA)
                        .requires(Blocks.FLOWERING_AZALEA_LEAVES)
                        .unlockedBy(getHasName(Blocks.FLOWERING_AZALEA_LEAVES), has(Blocks.FLOWERING_AZALEA_LEAVES))
                        .save(output);

                shapeless(RecipeCategory.MISC, ModBlocks.ASPEN_PLANKS, 4)
                        .requires(ModTags.Items.ASPEN_LOGS)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_LOG), has(ModBlocks.ASPEN_LOG))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_WOOD), has(ModBlocks.ASPEN_WOOD))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_ASPEN_LOG), has(ModBlocks.STRIPPED_ASPEN_LOG))
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_ASPEN_WOOD), has(ModBlocks.STRIPPED_ASPEN_WOOD))
                        .save(output);
                stairBuilder(ModBlocks.ASPEN_STAIRS, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.ASPEN_SLAB, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                fenceBuilder(ModBlocks.ASPEN_FENCE, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                fenceGateBuilder(ModBlocks.ASPEN_FENCE_GATE, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                doorBuilder(ModBlocks.ASPEN_DOOR, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                trapdoorBuilder(ModBlocks.ASPEN_TRAPDOOR, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                pressurePlateBuilder(RecipeCategory.MISC, ModBlocks.ASPEN_PRESSURE_PLATE, Ingredient.of(ModBlocks.ASPEN_PLANKS))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                shapeless(RecipeCategory.MISC, ModBlocks.ASPEN_BUTTON)
                        .requires(ModBlocks.ASPEN_PLANKS)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ASPEN_WOOD, 3)
                        .pattern("WW")
                        .pattern("WW")
                        .define('W', ModBlocks.ASPEN_LOG)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_LOG), has(ModBlocks.ASPEN_LOG))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.STRIPPED_ASPEN_WOOD, 3)
                        .pattern("WW")
                        .pattern("WW")
                        .define('W', ModBlocks.STRIPPED_ASPEN_LOG)
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_ASPEN_LOG), has(ModBlocks.STRIPPED_ASPEN_LOG))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.OAK_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.OAK_PLANKS)
                        .unlockedBy(getHasName(Blocks.OAK_PLANKS), has(Blocks.OAK_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SPRUCE_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.SPRUCE_PLANKS)
                        .unlockedBy(getHasName(Blocks.SPRUCE_PLANKS), has(Blocks.SPRUCE_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BIRCH_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.BIRCH_PLANKS)
                        .unlockedBy(getHasName(Blocks.BIRCH_PLANKS), has(Blocks.BIRCH_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.JUNGLE_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.JUNGLE_PLANKS)
                        .unlockedBy(getHasName(Blocks.JUNGLE_PLANKS), has(Blocks.JUNGLE_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ACACIA_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.ACACIA_PLANKS)
                        .unlockedBy(getHasName(Blocks.ACACIA_PLANKS), has(Blocks.ACACIA_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.DARK_OAK_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.DARK_OAK_PLANKS)
                        .unlockedBy(getHasName(Blocks.DARK_OAK_PLANKS), has(Blocks.DARK_OAK_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MANGROVE_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.MANGROVE_PLANKS)
                        .unlockedBy(getHasName(Blocks.MANGROVE_PLANKS), has(Blocks.MANGROVE_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CHERRY_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.CHERRY_PLANKS)
                        .unlockedBy(getHasName(Blocks.CHERRY_PLANKS), has(Blocks.CHERRY_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PALE_OAK_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.PALE_OAK_PLANKS)
                        .unlockedBy(getHasName(Blocks.PALE_OAK_PLANKS), has(Blocks.PALE_OAK_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BAMBOO_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.BAMBOO_PLANKS)
                        .unlockedBy(getHasName(Blocks.BAMBOO_PLANKS), has(Blocks.BAMBOO_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CRIMSON_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.CRIMSON_PLANKS)
                        .unlockedBy(getHasName(Blocks.CRIMSON_PLANKS), has(Blocks.CRIMSON_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WARPED_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.WARPED_PLANKS)
                        .unlockedBy(getHasName(Blocks.WARPED_PLANKS), has(Blocks.WARPED_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ASPEN_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', ModBlocks.ASPEN_PLANKS)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POPLAR_HERRINGBONE, 3)
                        .pattern("P ")
                        .pattern("PP")
                        .define('P', Blocks.POPLAR_PLANKS)
                        .unlockedBy(getHasName(Blocks.POPLAR_PLANKS), has(Blocks.POPLAR_PLANKS))
                        .save(output);

                shapeless(RecipeCategory.MISC, Blocks.OAK_PLANKS)
                        .requires(ModBlocks.OAK_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.OAK_HERRINGBONE), has(ModBlocks.OAK_HERRINGBONE))
                        .save(output, "oak_planks_from_oak_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.SPRUCE_PLANKS)
                        .requires(ModBlocks.SPRUCE_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.SPRUCE_HERRINGBONE), has(ModBlocks.SPRUCE_HERRINGBONE))
                        .save(output, "spruce_planks_from_spruce_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.BIRCH_PLANKS)
                        .requires(ModBlocks.BIRCH_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.BIRCH_HERRINGBONE), has(ModBlocks.BIRCH_HERRINGBONE))
                        .save(output, "birch_planks_from_birch_herringbone");
                shapeless(RecipeCategory.MISC, ModBlocks.ASPEN_PLANKS)
                        .requires(ModBlocks.ASPEN_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_HERRINGBONE), has(ModBlocks.ASPEN_HERRINGBONE))
                        .save(output, "aspen_planks_from_aspen_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.JUNGLE_PLANKS)
                        .requires(ModBlocks.JUNGLE_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.JUNGLE_HERRINGBONE), has(ModBlocks.JUNGLE_HERRINGBONE))
                        .save(output, "jungle_planks_from_jungle_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.ACACIA_PLANKS)
                        .requires(ModBlocks.ACACIA_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.ACACIA_HERRINGBONE), has(ModBlocks.ACACIA_HERRINGBONE))
                        .save(output, "acacia_planks_from_acacia_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.DARK_OAK_PLANKS)
                        .requires(ModBlocks.DARK_OAK_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.DARK_OAK_HERRINGBONE), has(ModBlocks.DARK_OAK_HERRINGBONE))
                        .save(output, "dark_oak_planks_from_dark_oak_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.MANGROVE_PLANKS)
                        .requires(ModBlocks.MANGROVE_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.MANGROVE_HERRINGBONE), has(ModBlocks.MANGROVE_HERRINGBONE))
                        .save(output, "mangrove_planks_from_mangrove_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.CHERRY_PLANKS)
                        .requires(ModBlocks.CHERRY_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.CHERRY_HERRINGBONE), has(ModBlocks.CHERRY_HERRINGBONE))
                        .save(output, "cherry_planks_from_cherry_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.PALE_OAK_PLANKS)
                        .requires(ModBlocks.PALE_OAK_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.PALE_OAK_HERRINGBONE), has(ModBlocks.PALE_OAK_HERRINGBONE))
                        .save(output, "pale_oak_planks_from_pale_oak_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.BAMBOO_PLANKS)
                        .requires(ModBlocks.BAMBOO_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.BAMBOO_HERRINGBONE), has(ModBlocks.BAMBOO_HERRINGBONE))
                        .save(output, "bamboo_planks_from_bamboo_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.CRIMSON_PLANKS)
                        .requires(ModBlocks.CRIMSON_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.CRIMSON_HERRINGBONE), has(ModBlocks.CRIMSON_HERRINGBONE))
                        .save(output, "crimson_planks_from_crimson_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.WARPED_PLANKS)
                        .requires(ModBlocks.WARPED_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.WARPED_HERRINGBONE), has(ModBlocks.WARPED_HERRINGBONE))
                        .save(output, "warped_planks_from_warped_herringbone");
                shapeless(RecipeCategory.MISC, Blocks.POPLAR_PLANKS)
                        .requires(ModBlocks.POPLAR_HERRINGBONE)
                        .unlockedBy(getHasName(ModBlocks.POPLAR_HERRINGBONE), has(ModBlocks.POPLAR_HERRINGBONE))
                        .save(output, "poplar_planks_from_poplar_herringbone");

                shapeless(RecipeCategory.MISC, Blocks.OAK_PLANKS)
                        .requires(ModBlocks.OAK_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.OAK_MOSAIC), has(ModBlocks.OAK_MOSAIC))
                        .save(output, "oak_planks_from_oak_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.SPRUCE_PLANKS)
                        .requires(ModBlocks.SPRUCE_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.SPRUCE_MOSAIC), has(ModBlocks.SPRUCE_MOSAIC))
                        .save(output, "spruce_planks_from_spruce_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.BIRCH_PLANKS)
                        .requires(ModBlocks.BIRCH_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.BIRCH_MOSAIC), has(ModBlocks.BIRCH_MOSAIC))
                        .save(output, "birch_planks_from_birch_mosaic");
                shapeless(RecipeCategory.MISC, ModBlocks.ASPEN_PLANKS)
                        .requires(ModBlocks.ASPEN_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_MOSAIC), has(ModBlocks.ASPEN_MOSAIC))
                        .save(output, "aspen_planks_from_aspen_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.JUNGLE_PLANKS)
                        .requires(ModBlocks.JUNGLE_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.JUNGLE_MOSAIC), has(ModBlocks.JUNGLE_MOSAIC))
                        .save(output, "jungle_planks_from_jungle_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.ACACIA_PLANKS)
                        .requires(ModBlocks.ACACIA_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.ACACIA_MOSAIC), has(ModBlocks.ACACIA_MOSAIC))
                        .save(output, "acacia_planks_from_acacia_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.DARK_OAK_PLANKS)
                        .requires(ModBlocks.DARK_OAK_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.DARK_OAK_MOSAIC), has(ModBlocks.DARK_OAK_MOSAIC))
                        .save(output, "dark_oak_planks_from_dark_oak_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.MANGROVE_PLANKS)
                        .requires(ModBlocks.MANGROVE_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.MANGROVE_MOSAIC), has(ModBlocks.MANGROVE_MOSAIC))
                        .save(output, "mangrove_planks_from_mangrove_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.CHERRY_PLANKS)
                        .requires(ModBlocks.CHERRY_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.CHERRY_MOSAIC), has(ModBlocks.CHERRY_MOSAIC))
                        .save(output, "cherry_planks_from_cherry_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.PALE_OAK_PLANKS)
                        .requires(ModBlocks.PALE_OAK_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.PALE_OAK_MOSAIC), has(ModBlocks.PALE_OAK_MOSAIC))
                        .save(output, "pale_oak_planks_from_pale_oak_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.BAMBOO_PLANKS)
                        .requires(Blocks.BAMBOO_MOSAIC)
                        .unlockedBy(getHasName(Blocks.BAMBOO_MOSAIC), has(Blocks.BAMBOO_MOSAIC))
                        .save(output, "bamboo_planks_from_bamboo_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.CRIMSON_PLANKS)
                        .requires(ModBlocks.CRIMSON_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.CRIMSON_MOSAIC), has(ModBlocks.CRIMSON_MOSAIC))
                        .save(output, "crimson_planks_from_crimson_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.WARPED_PLANKS)
                        .requires(ModBlocks.WARPED_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.WARPED_MOSAIC), has(ModBlocks.WARPED_MOSAIC))
                        .save(output, "warped_planks_from_warped_mosaic");
                shapeless(RecipeCategory.MISC, Blocks.POPLAR_PLANKS)
                        .requires(ModBlocks.POPLAR_MOSAIC)
                        .unlockedBy(getHasName(ModBlocks.POPLAR_MOSAIC), has(ModBlocks.POPLAR_MOSAIC))
                        .save(output, "poplar_planks_from_poplar_mosaic");

                shaped(RecipeCategory.MISC, ModBlocks.CALCITE_BRICKS, 4)
                        .pattern("CC")
                        .pattern("CC")
                        .define('C', Blocks.CALCITE)
                        .unlockedBy(getHasName(Blocks.CALCITE), has(Blocks.CALCITE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CALCITE_TILES, 4)
                        .pattern("CC")
                        .pattern("CC")
                        .define('C', ModBlocks.CALCITE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.CALCITE_BRICKS), has(ModBlocks.CALCITE_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.CALCITE_STAIRS, Ingredient.of(Blocks.CALCITE))
                        .unlockedBy(getHasName(Blocks.CALCITE), has(Blocks.CALCITE))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CALCITE_SLAB, Ingredient.of(Blocks.CALCITE))
                        .unlockedBy(getHasName(Blocks.CALCITE), has(Blocks.CALCITE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CALCITE_WALL, 6)
                        .pattern("CCC")
                        .pattern("CCC")
                        .define('C', Blocks.CALCITE)
                        .unlockedBy(getHasName(Blocks.CALCITE), has(Blocks.CALCITE))
                        .save(output);
                stairBuilder(ModBlocks.CALCITE_BRICK_STAIRS, Ingredient.of(ModBlocks.CALCITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CALCITE_BRICKS), has(ModBlocks.CALCITE_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_SLAB, Ingredient.of(ModBlocks.CALCITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CALCITE_BRICKS), has(ModBlocks.CALCITE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CALCITE_BRICK_WALL, 6)
                        .pattern("CCC")
                        .pattern("CCC")
                        .define('C', ModBlocks.CALCITE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.CALCITE_BRICKS), has(ModBlocks.CALCITE_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.CALCITE_TILE_STAIRS, Ingredient.of(ModBlocks.CALCITE_TILES))
                        .unlockedBy(getHasName(ModBlocks.CALCITE_TILES), has(ModBlocks.CALCITE_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_SLAB, Ingredient.of(ModBlocks.CALCITE_TILES))
                        .unlockedBy(getHasName(ModBlocks.CALCITE_TILES), has(ModBlocks.CALCITE_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CALCITE_TILE_WALL, 6)
                        .pattern("CCC")
                        .pattern("CCC")
                        .define('C', ModBlocks.CALCITE_TILES)
                        .unlockedBy(getHasName(ModBlocks.CALCITE_TILES), has(ModBlocks.CALCITE_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CHISELED_CALCITE_BRICKS)
                        .pattern("S")
                        .pattern("S")
                        .define('S', ModBlocks.CALCITE_BRICK_SLAB)
                        .unlockedBy(getHasName(ModBlocks.CALCITE_BRICK_SLAB), has(ModBlocks.CALCITE_BRICK_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICKS, 4)
                        .pattern("SS")
                        .pattern("SS")
                        .define('S', Blocks.SMOOTH_BASALT)
                        .unlockedBy(getHasName(Blocks.SMOOTH_BASALT), has(Blocks.SMOOTH_BASALT))
                        .save(output);
                stairBuilder(ModBlocks.SMOOTH_BASALT_STAIRS, Ingredient.of(Blocks.SMOOTH_BASALT))
                        .unlockedBy(getHasName(Blocks.SMOOTH_BASALT), has(Blocks.SMOOTH_BASALT))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_SLAB, Ingredient.of(Blocks.SMOOTH_BASALT))
                        .unlockedBy(getHasName(Blocks.SMOOTH_BASALT), has(Blocks.SMOOTH_BASALT))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_WALL, 6)
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.SMOOTH_BASALT)
                        .unlockedBy(getHasName(Blocks.SMOOTH_BASALT), has(Blocks.SMOOTH_BASALT))
                        .save(output);
                stairBuilder(ModBlocks.SMOOTH_BASALT_BRICK_STAIRS, Ingredient.of(ModBlocks.SMOOTH_BASALT_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SMOOTH_BASALT_BRICKS), has(ModBlocks.SMOOTH_BASALT_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_SLAB, Ingredient.of(ModBlocks.SMOOTH_BASALT_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.SMOOTH_BASALT_BRICKS), has(ModBlocks.SMOOTH_BASALT_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SMOOTH_BASALT_BRICK_WALL, 6)
                        .pattern("CCC")
                        .pattern("CCC")
                        .define('C', ModBlocks.SMOOTH_BASALT_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.SMOOTH_BASALT_BRICKS), has(ModBlocks.SMOOTH_BASALT_BRICKS))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', Blocks.POLISHED_GRANITE)
                        .unlockedBy(getHasName(Blocks.POLISHED_GRANITE), has(Blocks.POLISHED_GRANITE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICKS, 4)
                        .pattern("PP")
                        .pattern("PP")
                        .define('P', Blocks.POLISHED_GRANITE)
                        .unlockedBy(getHasName(Blocks.POLISHED_GRANITE), has(Blocks.POLISHED_GRANITE))
                        .save(output);
                stairBuilder(ModBlocks.POLISHED_GRANITE_BRICK_STAIRS, Ingredient.of(ModBlocks.POLISHED_GRANITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_GRANITE_BRICKS), has(ModBlocks.POLISHED_GRANITE_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_SLAB, Ingredient.of(ModBlocks.POLISHED_GRANITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_GRANITE_BRICKS), has(ModBlocks.POLISHED_GRANITE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_GRANITE_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.POLISHED_GRANITE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_GRANITE_BRICKS), has(ModBlocks.POLISHED_GRANITE_BRICKS))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', Blocks.POLISHED_DIORITE)
                        .unlockedBy(getHasName(Blocks.POLISHED_DIORITE), has(Blocks.POLISHED_DIORITE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICKS, 4)
                        .pattern("PP")
                        .pattern("PP")
                        .define('P', Blocks.POLISHED_DIORITE)
                        .unlockedBy(getHasName(Blocks.POLISHED_DIORITE), has(Blocks.POLISHED_DIORITE))
                        .save(output);
                stairBuilder(ModBlocks.POLISHED_DIORITE_BRICK_STAIRS, Ingredient.of(ModBlocks.POLISHED_DIORITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_DIORITE_BRICKS), has(ModBlocks.POLISHED_DIORITE_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_SLAB, Ingredient.of(ModBlocks.POLISHED_DIORITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_DIORITE_BRICKS), has(ModBlocks.POLISHED_DIORITE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_DIORITE_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.POLISHED_DIORITE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_DIORITE_BRICKS), has(ModBlocks.POLISHED_DIORITE_BRICKS))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', Blocks.POLISHED_ANDESITE)
                        .unlockedBy(getHasName(Blocks.POLISHED_ANDESITE), has(Blocks.POLISHED_ANDESITE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICKS, 4)
                        .pattern("PP")
                        .pattern("PP")
                        .define('P', Blocks.POLISHED_ANDESITE)
                        .unlockedBy(getHasName(Blocks.POLISHED_ANDESITE), has(Blocks.POLISHED_ANDESITE))
                        .save(output);
                stairBuilder(ModBlocks.POLISHED_ANDESITE_BRICK_STAIRS, Ingredient.of(ModBlocks.POLISHED_ANDESITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_ANDESITE_BRICKS), has(ModBlocks.POLISHED_ANDESITE_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_SLAB, Ingredient.of(ModBlocks.POLISHED_ANDESITE_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.POLISHED_ANDESITE_BRICKS), has(ModBlocks.POLISHED_ANDESITE_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POLISHED_ANDESITE_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.POLISHED_ANDESITE_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.POLISHED_ANDESITE_BRICKS), has(ModBlocks.POLISHED_ANDESITE_BRICKS))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.SMOOTH_SANDSTONE_WALL, 6)
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.SMOOTH_SANDSTONE)
                        .unlockedBy(getHasName(Blocks.SMOOTH_SANDSTONE), has(Blocks.SMOOTH_SANDSTONE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SMOOTH_RED_SANDSTONE_WALL, 6)
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.SMOOTH_RED_SANDSTONE)
                        .unlockedBy(getHasName(Blocks.SMOOTH_RED_SANDSTONE), has(Blocks.SMOOTH_RED_SANDSTONE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.STONE_WALL, 6)
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.STONE)
                        .unlockedBy(getHasName(Blocks.STONE), has(Blocks.STONE))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SMOOTH_QUARTZ_WALL, 6)
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.SMOOTH_QUARTZ)
                        .unlockedBy(getHasName(Blocks.SMOOTH_QUARTZ), has(Blocks.SMOOTH_QUARTZ))
                        .save(output);
                stairBuilder(ModBlocks.QUARTZ_BRICK_STAIRS, Ingredient.of(Blocks.QUARTZ_BRICKS))
                        .unlockedBy(getHasName(Blocks.QUARTZ_BRICKS), has(Blocks.QUARTZ_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_SLAB, Ingredient.of(Blocks.QUARTZ_BRICKS))
                        .unlockedBy(getHasName(Blocks.QUARTZ_BRICKS), has(Blocks.QUARTZ_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.QUARTZ_BRICK_WALL, 6)
                        .pattern("SSS")
                        .pattern("SSS")
                        .define('S', Blocks.QUARTZ_BRICKS)
                        .unlockedBy(getHasName(Blocks.QUARTZ_BRICKS), has(Blocks.QUARTZ_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.PACKED_MUD_STAIRS, Ingredient.of(Blocks.PACKED_MUD))
                        .unlockedBy(getHasName(Blocks.PACKED_MUD), has(Blocks.PACKED_MUD))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.PACKED_MUD_SLAB, Ingredient.of(Blocks.PACKED_MUD))
                        .unlockedBy(getHasName(Blocks.PACKED_MUD), has(Blocks.PACKED_MUD))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PACKED_MUD_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', Blocks.PACKED_MUD)
                        .unlockedBy(getHasName(Blocks.PACKED_MUD), has(Blocks.PACKED_MUD))
                        .save(output);

                stairBuilder(ModBlocks.AMETHYST_STAIRS, Ingredient.of(Blocks.AMETHYST_BLOCK))
                        .unlockedBy(getHasName(Blocks.AMETHYST_BLOCK), has(Blocks.AMETHYST_BLOCK))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.AMETHYST_SLAB, Ingredient.of(Blocks.AMETHYST_BLOCK))
                        .unlockedBy(getHasName(Blocks.AMETHYST_BLOCK), has(Blocks.AMETHYST_BLOCK))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.AMETHYST_WALL, 6)
                        .pattern("AAA")
                        .pattern("AAA")
                        .define('A', Blocks.AMETHYST_BLOCK)
                        .unlockedBy(getHasName(Blocks.AMETHYST_BLOCK), has(Blocks.AMETHYST_BLOCK))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.TERRACOTTA)
                        .unlockedBy(getHasName(Blocks.TERRACOTTA), has(Blocks.TERRACOTTA))
                        .save(output);
                stairBuilder(ModBlocks.TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_BRICKS), has(ModBlocks.TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_BRICKS), has(ModBlocks.TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_BRICKS), has(ModBlocks.TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.white())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.white()), has(Blocks.DYED_TERRACOTTA.white()))
                        .save(output);
                stairBuilder(ModBlocks.WHITE_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_BRICKS), has(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_BRICKS), has(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.WHITE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_BRICKS), has(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.lightGray())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.lightGray()), has(Blocks.DYED_TERRACOTTA.lightGray()))
                        .save(output);
                stairBuilder(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.gray())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.gray()), has(Blocks.DYED_TERRACOTTA.gray()))
                        .save(output);
                stairBuilder(ModBlocks.GRAY_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_BRICKS), has(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_BRICKS), has(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.GRAY_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_BRICKS), has(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.black())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.black()), has(Blocks.DYED_TERRACOTTA.black()))
                        .save(output);
                stairBuilder(ModBlocks.BLACK_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_BRICKS), has(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_BRICKS), has(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.BLACK_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_BRICKS), has(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.brown())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.brown()), has(Blocks.DYED_TERRACOTTA.brown()))
                        .save(output);
                stairBuilder(ModBlocks.BROWN_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_BRICKS), has(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_BRICKS), has(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.BROWN_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_BRICKS), has(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.red())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.red()), has(Blocks.DYED_TERRACOTTA.red()))
                        .save(output);
                stairBuilder(ModBlocks.RED_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_BRICKS), has(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_BRICKS), has(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.RED_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_BRICKS), has(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.orange())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.orange()), has(Blocks.DYED_TERRACOTTA.orange()))
                        .save(output);
                stairBuilder(ModBlocks.ORANGE_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_BRICKS), has(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_BRICKS), has(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.ORANGE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_BRICKS), has(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.yellow())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.yellow()), has(Blocks.DYED_TERRACOTTA.yellow()))
                        .save(output);
                stairBuilder(ModBlocks.YELLOW_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_BRICKS), has(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_BRICKS), has(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.YELLOW_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_BRICKS), has(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.lime())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.lime()), has(Blocks.DYED_TERRACOTTA.lime()))
                        .save(output);
                stairBuilder(ModBlocks.LIME_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_BRICKS), has(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_BRICKS), has(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.LIME_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_BRICKS), has(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.green())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.green()), has(Blocks.DYED_TERRACOTTA.green()))
                        .save(output);
                stairBuilder(ModBlocks.GREEN_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_BRICKS), has(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_BRICKS), has(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.GREEN_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_BRICKS), has(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.cyan())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.cyan()), has(Blocks.DYED_TERRACOTTA.cyan()))
                        .save(output);
                stairBuilder(ModBlocks.CYAN_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_BRICKS), has(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_BRICKS), has(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.CYAN_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_BRICKS), has(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.lightBlue())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.lightBlue()), has(Blocks.DYED_TERRACOTTA.lightBlue()))
                        .save(output);
                stairBuilder(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.blue())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.blue()), has(Blocks.DYED_TERRACOTTA.blue()))
                        .save(output);
                stairBuilder(ModBlocks.BLUE_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_BRICKS), has(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_BRICKS), has(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.BLUE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_BRICKS), has(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.purple())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.purple()), has(Blocks.DYED_TERRACOTTA.purple()))
                        .save(output);
                stairBuilder(ModBlocks.PURPLE_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_BRICKS), has(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_BRICKS), has(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.PURPLE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_BRICKS), has(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.magenta())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.magenta()), has(Blocks.DYED_TERRACOTTA.magenta()))
                        .save(output);
                stairBuilder(ModBlocks.MAGENTA_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), has(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), has(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.MAGENTA_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), has(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICKS, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', Blocks.DYED_TERRACOTTA.pink())
                        .unlockedBy(getHasName(Blocks.DYED_TERRACOTTA.pink()), has(Blocks.DYED_TERRACOTTA.pink()))
                        .save(output);
                stairBuilder(ModBlocks.PINK_TERRACOTTA_BRICK_STAIRS, Ingredient.of(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_BRICKS), has(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICK_SLAB, Ingredient.of(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_BRICKS), has(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_BRICK_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.PINK_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_BRICKS), has(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_BRICKS), has(ModBlocks.TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_TILES), has(ModBlocks.TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_TILES), has(ModBlocks.TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.TERRACOTTA_TILES), has(ModBlocks.TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.WHITE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_BRICKS), has(ModBlocks.WHITE_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.WHITE_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.WHITE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_TILES), has(ModBlocks.WHITE_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.WHITE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_TILES), has(ModBlocks.WHITE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WHITE_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.WHITE_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.WHITE_TERRACOTTA_TILES), has(ModBlocks.WHITE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_GRAY_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES), has(ModBlocks.LIGHT_GRAY_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.GRAY_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_BRICKS), has(ModBlocks.GRAY_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.GRAY_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.GRAY_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_TILES), has(ModBlocks.GRAY_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.GRAY_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_TILES), has(ModBlocks.GRAY_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GRAY_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.GRAY_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.GRAY_TERRACOTTA_TILES), has(ModBlocks.GRAY_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.BLACK_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_BRICKS), has(ModBlocks.BLACK_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.BLACK_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.BLACK_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_TILES), has(ModBlocks.BLACK_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.BLACK_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_TILES), has(ModBlocks.BLACK_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLACK_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.BLACK_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.BLACK_TERRACOTTA_TILES), has(ModBlocks.BLACK_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.BROWN_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_BRICKS), has(ModBlocks.BROWN_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.BROWN_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.BROWN_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_TILES), has(ModBlocks.BROWN_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.BROWN_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_TILES), has(ModBlocks.BROWN_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BROWN_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.BROWN_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.BROWN_TERRACOTTA_TILES), has(ModBlocks.BROWN_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.RED_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_BRICKS), has(ModBlocks.RED_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.RED_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.RED_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_TILES), has(ModBlocks.RED_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.RED_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_TILES), has(ModBlocks.RED_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.RED_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.RED_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.RED_TERRACOTTA_TILES), has(ModBlocks.RED_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.ORANGE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_BRICKS), has(ModBlocks.ORANGE_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.ORANGE_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.ORANGE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_TILES), has(ModBlocks.ORANGE_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.ORANGE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_TILES), has(ModBlocks.ORANGE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ORANGE_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.ORANGE_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.ORANGE_TERRACOTTA_TILES), has(ModBlocks.ORANGE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.YELLOW_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_BRICKS), has(ModBlocks.YELLOW_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.YELLOW_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.YELLOW_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_TILES), has(ModBlocks.YELLOW_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.YELLOW_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_TILES), has(ModBlocks.YELLOW_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.YELLOW_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.YELLOW_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.YELLOW_TERRACOTTA_TILES), has(ModBlocks.YELLOW_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.LIME_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_BRICKS), has(ModBlocks.LIME_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.LIME_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.LIME_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_TILES), has(ModBlocks.LIME_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.LIME_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_TILES), has(ModBlocks.LIME_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIME_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.LIME_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.LIME_TERRACOTTA_TILES), has(ModBlocks.LIME_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.GREEN_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_BRICKS), has(ModBlocks.GREEN_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.GREEN_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.GREEN_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_TILES), has(ModBlocks.GREEN_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.GREEN_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_TILES), has(ModBlocks.GREEN_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.GREEN_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.GREEN_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.GREEN_TERRACOTTA_TILES), has(ModBlocks.GREEN_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.CYAN_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_BRICKS), has(ModBlocks.CYAN_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.CYAN_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.CYAN_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_TILES), has(ModBlocks.CYAN_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.CYAN_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_TILES), has(ModBlocks.CYAN_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CYAN_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.CYAN_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.CYAN_TERRACOTTA_TILES), has(ModBlocks.CYAN_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.LIGHT_BLUE_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES), has(ModBlocks.LIGHT_BLUE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.BLUE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_BRICKS), has(ModBlocks.BLUE_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.BLUE_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.BLUE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_TILES), has(ModBlocks.BLUE_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.BLUE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_TILES), has(ModBlocks.BLUE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BLUE_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.BLUE_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.BLUE_TERRACOTTA_TILES), has(ModBlocks.BLUE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.PURPLE_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_BRICKS), has(ModBlocks.PURPLE_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.PURPLE_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.PURPLE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_TILES), has(ModBlocks.PURPLE_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.PURPLE_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_TILES), has(ModBlocks.PURPLE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PURPLE_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.PURPLE_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.PURPLE_TERRACOTTA_TILES), has(ModBlocks.PURPLE_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.MAGENTA_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_BRICKS), has(ModBlocks.MAGENTA_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.MAGENTA_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.MAGENTA_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_TILES), has(ModBlocks.MAGENTA_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.MAGENTA_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_TILES), has(ModBlocks.MAGENTA_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MAGENTA_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.MAGENTA_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.MAGENTA_TERRACOTTA_TILES), has(ModBlocks.MAGENTA_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILES, 4)
                        .pattern("TT")
                        .pattern("TT")
                        .define('T', ModBlocks.PINK_TERRACOTTA_BRICKS)
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_BRICKS), has(ModBlocks.PINK_TERRACOTTA_BRICKS))
                        .save(output);
                stairBuilder(ModBlocks.PINK_TERRACOTTA_TILE_STAIRS, Ingredient.of(ModBlocks.PINK_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_TILES), has(ModBlocks.PINK_TERRACOTTA_TILES))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILE_SLAB, Ingredient.of(ModBlocks.PINK_TERRACOTTA_TILES))
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_TILES), has(ModBlocks.PINK_TERRACOTTA_TILES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PINK_TERRACOTTA_TILE_WALL, 6)
                        .pattern("PPP")
                        .pattern("PPP")
                        .define('P', ModBlocks.PINK_TERRACOTTA_TILES)
                        .unlockedBy(getHasName(ModBlocks.PINK_TERRACOTTA_TILES), has(ModBlocks.PINK_TERRACOTTA_TILES))
                        .save(output);

                shapeless(RecipeCategory.MISC, Items.DYE.orange())
                        .requires(ModBlocks.MARIGOLD)
                        .unlockedBy(getHasName(ModBlocks.MARIGOLD), has(ModBlocks.MARIGOLD))
                        .save(output);

                shapeless(RecipeCategory.MISC, Items.DYE.purple())
                        .requires(ModBlocks.MAUVE_HEATHER)
                        .unlockedBy(getHasName(ModBlocks.MAUVE_HEATHER), has(ModBlocks.MAUVE_HEATHER))
                        .save(output);
                shapeless(RecipeCategory.MISC, Items.DYE.magenta())
                        .requires(ModBlocks.VIOLET_HEATHER)
                        .unlockedBy(getHasName(ModBlocks.VIOLET_HEATHER), has(ModBlocks.VIOLET_HEATHER))
                        .save(output);
                shapeless(RecipeCategory.MISC, Items.DYE.white())
                        .requires(ModBlocks.WHITE_HEATHER)
                        .unlockedBy(getHasName(ModBlocks.WHITE_HEATHER), has(ModBlocks.WHITE_HEATHER))
                        .save(output);

                shelf(ModBlocks.ASPEN_SHELF, ModBlocks.STRIPPED_ASPEN_LOG);
                shaped(RecipeCategory.MISC, ModBlocks.ASPEN_SIGN, 3)
                        .pattern("AAA")
                        .pattern("AAA")
                        .pattern(" S ")
                        .define('A', ModBlocks.ASPEN_PLANKS)
                        .define('S', Items.STICK)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_PLANKS), has(ModBlocks.ASPEN_PLANKS))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ASPEN_HANGING_SIGN, 6)
                        .pattern("I I")
                        .pattern("AAA")
                        .pattern("AAA")
                        .define('A', ModBlocks.STRIPPED_ASPEN_LOG)
                        .define('I', Items.IRON_CHAIN)
                        .unlockedBy(getHasName(ModBlocks.STRIPPED_ASPEN_LOG), has(ModBlocks.STRIPPED_ASPEN_LOG))
                        .save(output);
                woodenBoat(ModItems.ASPEN_BOAT, ModBlocks.ASPEN_PLANKS);
                chestBoat(ModItems.ASPEN_CHEST_BOAT, ModItems.ASPEN_BOAT);

                shaped(RecipeCategory.MISC, ModBlocks.REDSTONE_LANTERN)
                        .pattern("NNN")
                        .pattern("NRN")
                        .pattern("NNN")
                        .define('N', Items.IRON_NUGGET)
                        .define('R', Items.REDSTONE_TORCH)
                        .unlockedBy(getHasName(Items.IRON_NUGGET), has(Items.IRON_NUGGET))
                        .unlockedBy(getHasName(Items.REDSTONE_TORCH), has(Items.REDSTONE_TORCH))
                        .save(output);

                shaped(RecipeCategory.MISC, Items.STICK, 16)
                        .pattern("L")
                        .pattern("L")
                        .define('L', ItemTags.LOGS)
                        .unlockedBy(getHasName(Items.STICK), has(Items.STICK))
                        .save(output);
                shaped(RecipeCategory.MISC, Blocks.CALCITE, 2)
                        .pattern("DQ")
                        .pattern("QD")
                        .define('D', Blocks.DIORITE)
                        .define('Q', Items.QUARTZ)
                        .unlockedBy(getHasName(Blocks.DIORITE), has(Blocks.DIORITE))
                        .unlockedBy(getHasName(Items.QUARTZ), has(Items.QUARTZ))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.OAK_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.OAK_LEAVES)
                        .unlockedBy(getHasName(Blocks.OAK_LEAVES), has(Blocks.OAK_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SPRUCE_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.SPRUCE_LEAVES)
                        .unlockedBy(getHasName(Blocks.SPRUCE_LEAVES), has(Blocks.SPRUCE_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BIRCH_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.BIRCH_LEAVES)
                        .unlockedBy(getHasName(Blocks.BIRCH_LEAVES), has(Blocks.BIRCH_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ASPEN_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', ModBlocks.ASPEN_LEAVES)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_LEAVES), has(ModBlocks.ASPEN_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.JUNGLE_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.JUNGLE_LEAVES)
                        .unlockedBy(getHasName(Blocks.JUNGLE_LEAVES), has(Blocks.JUNGLE_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ACACIA_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.ACACIA_LEAVES)
                        .unlockedBy(getHasName(Blocks.ACACIA_LEAVES), has(Blocks.ACACIA_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.DARK_OAK_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.DARK_OAK_LEAVES)
                        .unlockedBy(getHasName(Blocks.DARK_OAK_LEAVES), has(Blocks.DARK_OAK_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MANGROVE_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.MANGROVE_LEAVES)
                        .unlockedBy(getHasName(Blocks.MANGROVE_LEAVES), has(Blocks.MANGROVE_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.AZALEA_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.AZALEA_LEAVES)
                        .unlockedBy(getHasName(Blocks.AZALEA_LEAVES), has(Blocks.AZALEA_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.FLOWERING_AZALEA_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.FLOWERING_AZALEA_LEAVES)
                        .unlockedBy(getHasName(Blocks.FLOWERING_AZALEA_LEAVES), has(Blocks.FLOWERING_AZALEA_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CHERRY_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.CHERRY_LEAVES)
                        .unlockedBy(getHasName(Blocks.CHERRY_LEAVES), has(Blocks.CHERRY_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WHITE_CHERRY_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', ModBlocks.WHITE_CHERRY_LEAVES)
                        .unlockedBy(getHasName(ModBlocks.WHITE_CHERRY_LEAVES), has(ModBlocks.WHITE_CHERRY_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PALE_OAK_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.PALE_OAK_LEAVES)
                        .unlockedBy(getHasName(Blocks.PALE_OAK_LEAVES), has(Blocks.PALE_OAK_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.RED_POPLAR_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.RED_POPLAR_LEAVES)
                        .unlockedBy(getHasName(Blocks.RED_POPLAR_LEAVES), has(Blocks.RED_POPLAR_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ORANGE_POPLAR_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.ORANGE_POPLAR_LEAVES)
                        .unlockedBy(getHasName(Blocks.ORANGE_POPLAR_LEAVES), has(Blocks.ORANGE_POPLAR_LEAVES))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.YELLOW_POPLAR_LEAF_PILE, 3)
                        .pattern("LL")
                        .define('L', Blocks.YELLOW_POPLAR_LEAVES)
                        .unlockedBy(getHasName(Blocks.YELLOW_POPLAR_LEAVES), has(Blocks.YELLOW_POPLAR_LEAVES))
                        .save(output);

                shaped(RecipeCategory.MISC, ModBlocks.OAK_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.OAK_SLAB)
                        .unlockedBy(getHasName(Blocks.OAK_SLAB), has(Blocks.OAK_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.SPRUCE_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.SPRUCE_SLAB)
                        .unlockedBy(getHasName(Blocks.SPRUCE_SLAB), has(Blocks.SPRUCE_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.BIRCH_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.BIRCH_SLAB)
                        .unlockedBy(getHasName(Blocks.BIRCH_SLAB), has(Blocks.BIRCH_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.JUNGLE_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.JUNGLE_SLAB)
                        .unlockedBy(getHasName(Blocks.JUNGLE_SLAB), has(Blocks.JUNGLE_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ACACIA_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.ACACIA_SLAB)
                        .unlockedBy(getHasName(Blocks.ACACIA_SLAB), has(Blocks.ACACIA_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.DARK_OAK_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.DARK_OAK_SLAB)
                        .unlockedBy(getHasName(Blocks.DARK_OAK_SLAB), has(Blocks.DARK_OAK_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.MANGROVE_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.MANGROVE_SLAB)
                        .unlockedBy(getHasName(Blocks.MANGROVE_SLAB), has(Blocks.MANGROVE_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CHERRY_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.CHERRY_SLAB)
                        .unlockedBy(getHasName(Blocks.CHERRY_SLAB), has(Blocks.CHERRY_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.PALE_OAK_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.PALE_OAK_SLAB)
                        .unlockedBy(getHasName(Blocks.PALE_OAK_SLAB), has(Blocks.PALE_OAK_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.CRIMSON_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.CRIMSON_SLAB)
                        .unlockedBy(getHasName(Blocks.CRIMSON_SLAB), has(Blocks.CRIMSON_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.WARPED_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.WARPED_SLAB)
                        .unlockedBy(getHasName(Blocks.WARPED_SLAB), has(Blocks.WARPED_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.ASPEN_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', ModBlocks.ASPEN_SLAB)
                        .unlockedBy(getHasName(ModBlocks.ASPEN_SLAB), has(ModBlocks.ASPEN_SLAB))
                        .save(output);
                shaped(RecipeCategory.MISC, ModBlocks.POPLAR_MOSAIC)
                        .pattern("S")
                        .pattern("S")
                        .define('S', Blocks.POPLAR_SLAB)
                        .unlockedBy(getHasName(Blocks.POPLAR_SLAB), has(Blocks.POPLAR_SLAB))
                        .save(output);
                stairBuilder(ModBlocks.OAK_MOSAIC_STAIRS, Ingredient.of(ModBlocks.OAK_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.OAK_MOSAIC), has(ModBlocks.OAK_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.OAK_MOSAIC_SLAB, Ingredient.of(ModBlocks.OAK_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.OAK_MOSAIC), has(ModBlocks.OAK_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.SPRUCE_MOSAIC_STAIRS, Ingredient.of(ModBlocks.SPRUCE_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.SPRUCE_MOSAIC), has(ModBlocks.SPRUCE_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.SPRUCE_MOSAIC_SLAB, Ingredient.of(ModBlocks.SPRUCE_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.SPRUCE_MOSAIC), has(ModBlocks.SPRUCE_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.BIRCH_MOSAIC_STAIRS, Ingredient.of(ModBlocks.BIRCH_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.BIRCH_MOSAIC), has(ModBlocks.BIRCH_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.BIRCH_MOSAIC_SLAB, Ingredient.of(ModBlocks.BIRCH_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.BIRCH_MOSAIC), has(ModBlocks.BIRCH_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.JUNGLE_MOSAIC_STAIRS, Ingredient.of(ModBlocks.JUNGLE_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.JUNGLE_MOSAIC), has(ModBlocks.JUNGLE_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.JUNGLE_MOSAIC_SLAB, Ingredient.of(ModBlocks.JUNGLE_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.JUNGLE_MOSAIC), has(ModBlocks.JUNGLE_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.ACACIA_MOSAIC_STAIRS, Ingredient.of(ModBlocks.ACACIA_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.ACACIA_MOSAIC), has(ModBlocks.ACACIA_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.ACACIA_MOSAIC_SLAB, Ingredient.of(ModBlocks.ACACIA_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.ACACIA_MOSAIC), has(ModBlocks.ACACIA_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.DARK_OAK_MOSAIC_STAIRS, Ingredient.of(ModBlocks.DARK_OAK_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.DARK_OAK_MOSAIC), has(ModBlocks.DARK_OAK_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.DARK_OAK_MOSAIC_SLAB, Ingredient.of(ModBlocks.DARK_OAK_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.DARK_OAK_MOSAIC), has(ModBlocks.DARK_OAK_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.MANGROVE_MOSAIC_STAIRS, Ingredient.of(ModBlocks.MANGROVE_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.MANGROVE_MOSAIC), has(ModBlocks.MANGROVE_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.MANGROVE_MOSAIC_SLAB, Ingredient.of(ModBlocks.MANGROVE_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.MANGROVE_MOSAIC), has(ModBlocks.MANGROVE_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.CHERRY_MOSAIC_STAIRS, Ingredient.of(ModBlocks.CHERRY_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.CHERRY_MOSAIC), has(ModBlocks.CHERRY_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CHERRY_MOSAIC_SLAB, Ingredient.of(ModBlocks.CHERRY_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.CHERRY_MOSAIC), has(ModBlocks.CHERRY_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.PALE_OAK_MOSAIC_STAIRS, Ingredient.of(ModBlocks.PALE_OAK_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.PALE_OAK_MOSAIC), has(ModBlocks.PALE_OAK_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.PALE_OAK_MOSAIC_SLAB, Ingredient.of(ModBlocks.PALE_OAK_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.PALE_OAK_MOSAIC), has(ModBlocks.PALE_OAK_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.CRIMSON_MOSAIC_STAIRS, Ingredient.of(ModBlocks.CRIMSON_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.CRIMSON_MOSAIC), has(ModBlocks.CRIMSON_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.CRIMSON_MOSAIC_SLAB, Ingredient.of(ModBlocks.CRIMSON_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.CRIMSON_MOSAIC), has(ModBlocks.CRIMSON_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.WARPED_MOSAIC_STAIRS, Ingredient.of(ModBlocks.WARPED_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.WARPED_MOSAIC), has(ModBlocks.WARPED_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.WARPED_MOSAIC_SLAB, Ingredient.of(ModBlocks.WARPED_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.WARPED_MOSAIC), has(ModBlocks.WARPED_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.ASPEN_MOSAIC_STAIRS, Ingredient.of(ModBlocks.ASPEN_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_MOSAIC), has(ModBlocks.ASPEN_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.ASPEN_MOSAIC_SLAB, Ingredient.of(ModBlocks.ASPEN_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.ASPEN_MOSAIC), has(ModBlocks.ASPEN_MOSAIC))
                        .save(output);
                stairBuilder(ModBlocks.POPLAR_MOSAIC_STAIRS, Ingredient.of(ModBlocks.POPLAR_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.POPLAR_MOSAIC), has(ModBlocks.POPLAR_MOSAIC))
                        .save(output);
                slabBuilder(RecipeCategory.MISC, ModBlocks.POPLAR_MOSAIC_SLAB, Ingredient.of(ModBlocks.POPLAR_MOSAIC))
                        .unlockedBy(getHasName(ModBlocks.POPLAR_MOSAIC), has(ModBlocks.POPLAR_MOSAIC))
                        .save(output);

            }
        };
    }

    @Override
    public String getName() {
        return "Picturesque Recipes";
    }
}