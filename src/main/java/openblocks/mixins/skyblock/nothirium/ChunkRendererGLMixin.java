package openblocks.mixins.skyblock.nothirium;

import com.llamalad7.mixinextras.sugar.Local;
import meldexun.matrixutil.Matrix4f;
import meldexun.nothirium.api.renderer.chunk.ChunkRenderPass;
import meldexun.nothirium.mc.renderer.chunk.ChunkRendererGL20;
import meldexun.nothirium.mc.renderer.chunk.ChunkRendererGL42;
import meldexun.nothirium.mc.renderer.chunk.ChunkRendererGL43;
import meldexun.nothirium.mc.util.BlockRenderLayerUtil;
import openblocks.client.renderer.skyblock.NothiriumSkyBlockRenderer;
import openblocks.client.renderer.skyblock.SkyBlockRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = { ChunkRendererGL20.class, ChunkRendererGL42.class, ChunkRendererGL43.class }, remap = false)
public abstract class ChunkRendererGLMixin {
	@Inject(
		method = "renderChunks",
		at = @At(value = "INVOKE", target = "Lmeldexun/nothirium/mc/util/FogUtil;setupFogFromGL(Lmeldexun/renderlib/util/GLShader;)V", shift = At.Shift.AFTER)
	)
	private void openblocks$beginSky(
		ChunkRenderPass pass,
		CallbackInfo ci,
		@Local Matrix4f matrix
	) {
		if (BlockRenderLayerUtil.getBlockRenderLayer(pass) == SkyBlockRenderer.LAYER) {
			// switch to skyblock shader, discarding already setup shader state from nothirium
			((NothiriumSkyBlockRenderer) SkyBlockRenderer.INSTANCE).preRenderLayer(matrix);
		}
	}
}
