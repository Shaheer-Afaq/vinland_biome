package vinland_biome.biome;

import net.minecraft.resources.Identifier;
import terrablender.api.Regions;
import terrablender.api.SurfaceRuleManager;
import terrablender.api.TerraBlenderApi;
import vinland_biome.VinlandBiome;
import vinland_biome.biome.surface.ModSurfaceRules;

public class ModTerrablenderAPI implements TerraBlenderApi {
    @Override
    public void onTerraBlenderInitialized() {
        Regions.register(new ModOverworldRegion(Identifier.fromNamespaceAndPath(VinlandBiome.MOD_ID, "overworld"), 4));

        SurfaceRuleManager.addSurfaceRules(SurfaceRuleManager.RuleCategory.OVERWORLD, VinlandBiome.MOD_ID, biomes -> ModSurfaceRules.makeRules(biomes));
    }
}
