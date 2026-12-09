//package com.snowyhill.coconutpalmmod.worldgen.features;

import com.mojang.serialization.Codec;
import com.snowyhill.coconutpalmmod.worldgen.biome.ModBiomes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.NoneFeatureConfiguration;

/** Experimental fill-only terrain feature. Does not alter the vanilla noise router. */
//public class ArchipelagoTerrainFeature extends Feature<NoneFeatureConfiguration> {
//    private static final int BASE_OFFSET = -4;
//    private static final int AMPLITUDE = 9;
//    private static final int MAIN_SCALE = 30;
//    private static final int DETAIL_SCALE = 10;
//    private static final int EDGE_WIDTH = 8;
//
//    public ArchipelagoTerrainFeature(Codec<NoneFeatureConfiguration> codec) {
//        super(codec);
//    }
//
//    @Override
//    public boolean place(FeaturePlaceContext<NoneFeatureConfiguration> context) {
//        WorldGenLevel level = context.level();
//        int sea = level.getSeaLevel();
//        long seed = level.getSeed();
//        int startX = context.origin().getX() & ~15;
//        int startZ = context.origin().getZ() & ~15;
//        BlockPos.MutableBlockPos pos = new BlockPos.MutableBlockPos();
//        boolean changed = false;
//        for (int x = startX; x < startX + 16; x++) {
//            for (int z = startZ; z < startZ + 16; z++) {
//                if (!isArchipelago(level, pos, x, sea, z)) continue;
//                // Only open sea columns; never remove existing land.
//                if (!level.getBlockState(pos.set(x, sea - 1, z)).is(Blocks.WATER)) continue;
//                int floor = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, x, z) - 1;
//                if (floor < level.getMinBuildHeight() || floor >= sea - 1) continue;
//                double n = 0.8 * noise(seed, x, z, MAIN_SCALE)
//                        + 0.2 * noise(seed ^ 0x9E3779B97F4A7C15L, x, z, DETAIL_SCALE);
//                int desired = sea + BASE_OFFSET + (int)Math.round(AMPLITUDE * n);
//                // Blend towards the original floor at nearby biome boundaries.
//                double edge = 1.0;
//                for (int d = 1; d <= EDGE_WIDTH; d++) {
//                    if (!isArchipelago(level, pos, x+d, sea, z)
//                            || !isArchipelago(level, pos, x-d, sea, z)
//                            || !isArchipelago(level, pos, x, sea, z+d)
//                            || !isArchipelago(level, pos, x, sea, z-d)) {
//                        edge = (d-1)/(double)EDGE_WIDTH;
//                        break;
//                    }
//                }
//                int target = floor + (int)Math.round(Math.max(0, desired-floor)*edge);
//                if (edge <= 0.0) continue;
//                if (target <= floor) {
//                    // Where no fill is needed, cover exposed soil on the seabed.
//                    if (floor < sea - 1) {
//                        BlockState old = level.getBlockState(pos.set(x, floor, z));
//                        if ((old.is(Blocks.DIRT) || old.is(Blocks.GRASS_BLOCK)
//                                || old.is(Blocks.COARSE_DIRT) || old.is(Blocks.ROOTED_DIRT))
//                                && level.getBlockState(pos.set(x, floor + 1, z)).is(Blocks.WATER)
//                                && level.getBlockState(pos.set(x, floor - 1, z))
//                                .isFaceSturdy(level, pos, net.minecraft.core.Direction.UP)) {
//                            changed |= level.setBlock(pos.set(x, floor, z), Blocks.SAND.defaultBlockState(), 2);
//                        }
//                    }
//                    continue;
//                }
//                // Check the entire column before writing. Do not overwrite structures/plants.
//                boolean clear = true;
//                for (int y = floor + 1; y <= target; y++) {
//                    BlockState old = level.getBlockState(pos.set(x,y,z));
//                    if (y < sea ? !old.is(Blocks.WATER) : !old.isAir()) {
//                        clear = false; break;
//                    }
//                }
//                if (!clear) continue;
//                boolean grassy = target >= sea + 2;
//                for (int y = floor + 1; y <= target; y++) {
//                    int depth = target-y;
//                    BlockState state = grassy && y >= sea
//                            ? (depth == 0 ? Blocks.GRASS_BLOCK : depth <= 2 ? Blocks.DIRT : Blocks.SANDSTONE).defaultBlockState()
//                            : (depth <= 1 ? Blocks.SAND : Blocks.SANDSTONE).defaultBlockState();
//                    changed |= level.setBlock(pos.set(x,y,z), state, 2);
//                }
//            }
//        }
//        return changed;
//    }
//
//    private static boolean isArchipelago(WorldGenLevel level, BlockPos.MutableBlockPos pos,
//                                         int x, int sea, int z) {
//        // Raw quart biome lookup avoids the random offset in block biome sampling.
//        return level.getNoiseBiome(x >> 2, (sea-1) >> 2, z >> 2)
//                .is(ModBiomes.TROPICAL_ARCHIPELAGO)
//                && level.getNoiseBiome(x >> 2, sea >> 2, z >> 2)
//                .is(ModBiomes.TROPICAL_ARCHIPELAGO);
//    }
//
//    private static double noise(long seed, int x, int z, int scale) {
//        int gx = Math.floorDiv(x, scale), gz = Math.floorDiv(z, scale);
//        double tx = smooth(Math.floorMod(x, scale)/(double)scale);
//        double tz = smooth(Math.floorMod(z, scale)/(double)scale);
//        return lerp(tz, lerp(tx, hash(seed,gx,gz), hash(seed,gx+1,gz)),
//                lerp(tx, hash(seed,gx,gz+1), hash(seed,gx+1,gz+1)));
//    }
//    private static double smooth(double t) { return t*t*(3-2*t); }
//    private static double lerp(double t, double a, double b) { return a+t*(b-a); }
//    private static double hash(long seed, int x, int z) {
//        long h = seed ^ (x * 341873128712L) ^ (z * 132897987541L);
//        h = (h ^ (h >>> 30)) * 0xBF58476D1CE4E5B9L;
//        h = (h ^ (h >>> 27)) * 0x94D049BB133111EBL;
//        h ^= h >>> 31;
//        return (h >>> 11) * 0x1.0p-53 * 2.0 - 1.0;
//    }
//}