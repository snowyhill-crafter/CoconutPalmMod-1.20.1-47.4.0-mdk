package com.snowyhill.coconutpalmmod.worldgen.placement;


import com.snowyhill.coconutpalmmod.CoconutPalmMod;
import com.snowyhill.coconutpalmmod.registry.ModBlocks;
import com.snowyhill.coconutpalmmod.worldgen.features.ModFeatures;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.data.worldgen.features.AquaticFeatures;
import net.minecraft.data.worldgen.features.TreeFeatures;
import net.minecraft.data.worldgen.placement.PlacementUtils;
import net.minecraft.data.worldgen.placement.VegetationPlacements;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.*;

import java.util.List;
import net.minecraft.world.level.levelgen.placement.BlockPredicateFilter;
import net.minecraft.world.level.levelgen.blockpredicates.BlockPredicate;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.core.BlockPos;

public class ModPlacement {

   // public static final ResourceKey<PlacedFeature> ARCHIPELAGO_TERRAIN =
   //         createKey("archipelago_terrain");

    public static final ResourceKey<PlacedFeature> COCONUT_PALM_TREE =
            createKey("coconut_palm_tree");


    public static final ResourceKey<PlacedFeature> HIBISCUS_MAGENTA_BUSH =
            createKey("hibiscus_magenta_bush");

    public static final ResourceKey<PlacedFeature> HIBISCUS_PINK_BUSH =
            createKey("hibiscus_pink_bush");

    public static final ResourceKey<PlacedFeature> HIBISCUS_ORANGE_BUSH =
            createKey("hibiscus_orange_bush");

    public static final ResourceKey<PlacedFeature> JUNGLE_BUSH =
            createKey("jungle_bush");

    public static final ResourceKey<PlacedFeature>
            SHALLOW_WATER =
            createKey("shallow_water");

    public static final ResourceKey<PlacedFeature> TROPICAL_BEACH_CORAL =
            createKey("tropical_beach_coral");




    public static void bootstap(BootstapContext<PlacedFeature> context) {
        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures =
                context.lookup(Registries.CONFIGURED_FEATURE);


        // Decoration origin = chunk corner. No random offset or biome filter:
        // the Feature checks each column itself, including biome edges.
        //PlacementUtils.register(context, ARCHIPELAGO_TERRAIN,
                //configuredFeatures.getOrThrow(ModFeatures.ARCHIPELAGO_TERRAIN_KEY),
                //List.of());

        // 木の配置情報を設定
        List<PlacementModifier> coconutPlacements = new java.util.ArrayList<>(
                VegetationPlacements.treePlacement(
                        PlacementUtils.countExtra(1, 0.5f, 1),//発生頻度
                        ModBlocks.COCONUT_PALM_SPROUTS.get()
                )
        );

        //coconutPlacements.add(BeachGrassPatchPlacement.of(1));//水との距離

        PlacementUtils.register(context, COCONUT_PALM_TREE,
                configuredFeatures.getOrThrow(ModFeatures.COCONUT_PALM_TREE_KEY),
                coconutPlacements);



        PlacementUtils.register(context, HIBISCUS_MAGENTA_BUSH,
                configuredFeatures.getOrThrow(ModFeatures.HIBISCUS_MAGENTA_BUSH_KEY),
                CountPlacement.of(1),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.matchesBlocks(
                                new BlockPos(0, -1, 0),
                                Blocks.GRASS_BLOCK)),
                // ★寒冷バイオーム隣接時は生成しない
                //   BeachGrassPatchPlacement.of(0),
                BiomeFilter.biome()
        );

        PlacementUtils.register(context, HIBISCUS_PINK_BUSH,
                configuredFeatures.getOrThrow(ModFeatures.HIBISCUS_PINK_BUSH_KEY),
                CountPlacement.of(1),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.matchesBlocks(
                                new BlockPos(0, -1, 0),
                                Blocks.GRASS_BLOCK)),
                // ★寒冷バイオーム隣接時は生成しない
                //BeachGrassPatchPlacement.of(0),
                BiomeFilter.biome()
        );

        PlacementUtils.register(context, HIBISCUS_ORANGE_BUSH,
                configuredFeatures.getOrThrow(ModFeatures.HIBISCUS_ORANGE_BUSH_KEY),
                CountPlacement.of(1),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP,
                BlockPredicateFilter.forPredicate(
                        BlockPredicate.matchesBlocks(
                                new BlockPos(0, -1, 0),
                                Blocks.GRASS_BLOCK)),
                // ★寒冷バイオーム隣接時は生成しない
                //BeachGrassPatchPlacement.of(0),
                BiomeFilter.biome()
        );

        PlacementUtils.register(context, JUNGLE_BUSH,

                configuredFeatures.getOrThrow(TreeFeatures.JUNGLE_BUSH),

                CountPlacement.of(1),

                InSquarePlacement.spread(),

                PlacementUtils.HEIGHTMAP,

                BlockPredicateFilter.forPredicate(
                        BlockPredicate.matchesBlocks(
                                new BlockPos(0, -1, 0),
                                Blocks.GRASS_BLOCK
                        )
                ),

                // ★寒冷バイオーム隣接時は生成しない
                //BeachGrassPatchPlacement.of(0),

                BiomeFilter.biome()
        );

        PlacementUtils.register(
                context,

                SHALLOW_WATER,

                configuredFeatures.getOrThrow(
                        ModFeatures.SHALLOW_WATER_KEY
                ),

                // 1チャンクにつき候補2回
                CountPlacement.of(2),

                // チャンク内にランダム配置
                InSquarePlacement.spread(),

                // 海底位置を基準にする
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,

                // このFeatureを登録したBiomeだけ
                BiomeFilter.biome()
        );


        PlacementUtils.register(
                context,
                TROPICAL_BEACH_CORAL,
                configuredFeatures.getOrThrow(AquaticFeatures.WARM_OCEAN_VEGETATION),

                CountPlacement.of(2),
                InSquarePlacement.spread(),
                PlacementUtils.HEIGHTMAP_OCEAN_FLOOR,
                BiomeFilter.biome()
        );


    }

    private static ResourceKey<PlacedFeature> createKey(String name) {
        return ResourceKey.create(Registries.PLACED_FEATURE,
                new ResourceLocation(CoconutPalmMod.MOD_ID, name));
    }


    //githubからこぴぺ


    private static List<PlacementModifier> orePlacement(PlacementModifier pCountPlacement, PlacementModifier pHeightRange) {
        return List.of(pCountPlacement, InSquarePlacement.spread(), pHeightRange, BiomeFilter.biome());
    }

    private static List<PlacementModifier> commonOrePlacement(int pCount, PlacementModifier pHeightRange) {
        return orePlacement(CountPlacement.of(pCount), pHeightRange);
    }

    private static List<PlacementModifier> rareOrePlacement(int pChance, PlacementModifier pHeightRange) {
        return orePlacement(RarityFilter.onAverageOnceEvery(pChance), pHeightRange);
    }

}
