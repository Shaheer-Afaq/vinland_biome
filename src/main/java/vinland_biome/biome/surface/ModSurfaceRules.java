package vinland_biome.biome.surface;

import net.minecraft.core.HolderGetter;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.SurfaceRules;
import net.minecraft.world.level.levelgen.placement.CaveSurface;
import vinland_biome.biome.ModBiomes;

public class ModSurfaceRules {
    private static final SurfaceRules.RuleSource DIRT = makeStateRule(Blocks.DIRT);
    private static final SurfaceRules.RuleSource GRASS_BLOCK = makeStateRule(Blocks.GRASS_BLOCK);

    public static SurfaceRules.RuleSource makeRules(HolderGetter<Biome> biomes) {
        SurfaceRules.ConditionSource isAtOrAboveWaterLevel = SurfaceRules.waterBlockCheck(-1, 0);

        SurfaceRules.RuleSource grassSurface = SurfaceRules.sequence(SurfaceRules.ifTrue(isAtOrAboveWaterLevel, GRASS_BLOCK), DIRT);


        SurfaceRules.ConditionSource stoneDepthFloor =
                SurfaceRules.stoneDepthCheck(0, false, CaveSurface.FLOOR);
        SurfaceRules.ConditionSource stoneDepthCeiling =
                SurfaceRules.stoneDepthCheck(0, false, CaveSurface.CEILING);

        return SurfaceRules.sequence(
                SurfaceRules.sequence(
                    SurfaceRules.ifTrue(SurfaceRules.isBiome(biomes, ModBiomes.VINLAND_BIOME), SurfaceRules.ifTrue(stoneDepthFloor, DIRT)),
                    SurfaceRules.ifTrue(stoneDepthCeiling, GRASS_BLOCK)),
                    SurfaceRules.ifTrue(stoneDepthFloor, grassSurface)
        );
    }

    private static SurfaceRules.RuleSource makeStateRule(Block block) {
        return SurfaceRules.state(block.defaultBlockState());
    }
}