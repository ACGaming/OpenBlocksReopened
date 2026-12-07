package openblocks.mixins.skyblock.celeritas;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.util.BlockRenderLayer;
import openblocks.client.renderer.skyblock.CeleritasSkyBlockRenderer;
import openblocks.client.renderer.skyblock.SkyBlockRenderer;
import org.embeddedt.embeddium.impl.render.chunk.terrain.TerrainRenderPass;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.taumc.celeritas.impl.render.terrain.VintageRenderPassConfigurationBuilder;

@Mixin(value = VintageRenderPassConfigurationBuilder.class, remap = false)
public abstract class PassConfigurationMixin {
	@ModifyReturnValue(method = "builderForRenderType", at = @At("RETURN"))
	private static TerrainRenderPass.TerrainRenderPassBuilder openblocks$skyPass(
		TerrainRenderPass.TerrainRenderPassBuilder original,
		BlockRenderLayer chunkRenderType
	) {
		if (chunkRenderType == SkyBlockRenderer.LAYER) {
			return original
				.hasNoLightmap(true)
				.extraDefine(CeleritasSkyBlockRenderer.DEFINE, "1");
		}
		return original;
	}
}
