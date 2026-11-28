package openblocks.mixins.skyblock.celeritas;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import openblocks.client.renderer.skyblock.CeleritasSkyBlockRenderer;
import org.embeddedt.embeddium.impl.render.chunk.compile.pipeline.BakedQuadGroupAnalyzer;
import org.embeddedt.embeddium.impl.render.chunk.terrain.material.Material;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(value = BakedQuadGroupAnalyzer.class, remap = false)
public abstract class BakedQuadGroupAnalyzerMixin {
	@ModifyReturnValue(method = "chooseOptimalMaterial", at = @At("RETURN"))
	private static Material openblocks$preserveSkyMaterial(Material result, int analyzerFlags, Material defaultMaterial) {
		return CeleritasSkyBlockRenderer.isSky(defaultMaterial.pass)
			   ? defaultMaterial
			   : result;
	}
}
