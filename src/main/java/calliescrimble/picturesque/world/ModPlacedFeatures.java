package calliescrimble.picturesque.world;

import calliescrimble.picturesque.Picturesque;
import calliescrimble.picturesque.block.ModBlocks;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.heightproviders.UniformHeight;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;

public class ModPlacedFeatures {

    public static final ResourceKey<PlacedFeature> ASPEN_PLACED_KEY = registerKey("aspen_placed");
    public static final ResourceKey<PlacedFeature> WHITE_CHERRY_PLACED_KEY = registerKey("white_cherry_placed");
    public static final ResourceKey<PlacedFeature> MARIGOLD_PLACED_KEY = registerKey("marigold_placed");
    public static final ResourceKey<PlacedFeature> MAUVE_HEATHER_PLACED_KEY = registerKey("mauve_heather_placed");
    public static final ResourceKey<PlacedFeature> VIOLET_HEATHER_PLACED_KEY = registerKey("violet_heather_placed");
    public static final ResourceKey<PlacedFeature> WHITE_HEATHER_PLACED_KEY = registerKey("white_heather_placed");
    public static final ResourceKey<PlacedFeature> MOSS_SPROUTS_PLACED_KEY = registerKey("moss_sprouts_placed");
    public static final ResourceKey<PlacedFeature> IVY_PLACED_KEY = registerKey("ivy_placed");

    public static void bootstrap(BootstrapContext<PlacedFeature> context) {

        HolderGetter<Feature> features =
                context.lookup(Registries.FEATURE);


        PlacementUtils.register(
                context,
                ASPEN_PLACED_KEY,
                features.getOrThrow(ModFeatures.ASPEN_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(2, 0.1F, 2),
                        ModBlocks.ASPEN_SAPLING
                )
        );


        PlacementUtils.register(
                context,
                WHITE_CHERRY_PLACED_KEY,
                features.getOrThrow(ModFeatures.WHITE_CHERRY_KEY),
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(4, 0.1F, 2),
                        ModBlocks.WHITE_CHERRY_SAPLING
                )
        );


        PlacementUtils.register(
                context,
                MARIGOLD_PLACED_KEY,
                features.getOrThrow(ModFeatures.MARIGOLD_KEY),
                RarityFilter.onAverageOnceEvery(8),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                OffsetPlacement.ofTriangle(8, 4),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE
                )
        );


        PlacementUtils.register(
                context,
                MAUVE_HEATHER_PLACED_KEY,
                features.getOrThrow(ModFeatures.MAUVE_HEATHER_KEY),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                OffsetPlacement.ofTriangle(8, 4),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE
                )
        );


        PlacementUtils.register(
                context,
                VIOLET_HEATHER_PLACED_KEY,
                features.getOrThrow(ModFeatures.VIOLET_HEATHER_KEY),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                OffsetPlacement.ofTriangle(8, 4),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE
                )
        );


        PlacementUtils.register(
                context,
                WHITE_HEATHER_PLACED_KEY,
                features.getOrThrow(ModFeatures.WHITE_HEATHER_KEY),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BiomeFilter.biome(),
                CountPlacement.of(64),
                OffsetPlacement.ofTriangle(8, 4),
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.ONLY_IN_AIR_PREDICATE
                )
        );

        PlacementUtils.register(
                context,
                MOSS_SPROUTS_PLACED_KEY,
                features.getOrThrow(ModFeatures.MOSS_SPROUTS_KEY),
                CountPlacement.of(256),
                InSquarePlacement.spread(),
                PlacementUtils.RANGE_BOTTOM_TO_MAX_TERRAIN_HEIGHT,
                EnvironmentScanPlacement.scanningFor(
                        Direction.DOWN,
                        BlockPredicate.allOf(
                                BlockPredicate.ONLY_IN_AIR_PREDICATE,
                                BlockPredicate.matchesBlocks(Direction.DOWN, Blocks.MOSS_BLOCK)
                        ),
                        BlockPredicate.ONLY_IN_AIR_PREDICATE,
                        32
                ),
                BiomeFilter.biome()
        );

        context.register(
                IVY_PLACED_KEY,
                new PlacedFeature(
                        context.lookup(Registries.FEATURE)
                                .getOrThrow(ModFeatures.IVY_KEY), List.of
                                (CountPlacement.of(UniformInt.of(104, 157)),
                                HeightRangePlacement.of(UniformHeight.of
                                        (VerticalAnchor.aboveBottom(0),
                                         VerticalAnchor.absolute(256))),
                                InSquarePlacement.spread(),
                                SurfaceRelativeThresholdFilter.of
                                        (        Heightmap.Types.OCEAN_FLOOR_WG,
                                                Integer.MIN_VALUE,
                                                -13))));

    }


    public static ResourceKey<PlacedFeature> registerKey(String name) {
        return ResourceKey.create(
                Registries.PLACED_FEATURE,
                Identifier.fromNamespaceAndPath(
                        Picturesque.MOD_ID,
                        name
                )
        );
    }
}