package openblocks.mixins.skyblock.celeritas;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import openblocks.client.renderer.skyblock.CeleritasSkyBlockRenderer;
import org.embeddedt.embeddium.impl.render.chunk.terrain.material.Material;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.taumc.celeritas.impl.render.terrain.compile.VintageChunkBuildContext;

@Mixin(value = VintageChunkBuildContext.class, remap = false)
public abstract class VintageChunkBuildContextMixin {
	@ModifyReturnValue(method = "selectMaterial", at = @At("RETURN"))
	private Material openblocks$useRenderPassOptimization(Material result, Material material) {
		return CeleritasSkyBlockRenderer.isSky(material.pass)
			   ? material
			   : result;
	}
}
