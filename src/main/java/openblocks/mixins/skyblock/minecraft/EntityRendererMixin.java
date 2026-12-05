package openblocks.mixins.skyblock.minecraft;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EntityRenderer;
import net.minecraft.client.renderer.texture.TextureMap;
import net.minecraft.entity.Entity;
import openblocks.client.renderer.skyblock.SkyBlockRenderer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(EntityRenderer.class)
public class EntityRendererMixin {
	@Inject(method = "renderWorldPass", at = @At(
		value = "INVOKE_STRING",
		target = "Lnet/minecraft/profiler/Profiler;endStartSection(Ljava/lang/String;)V",
		args = "ldc=prepareterrain",
		shift = At.Shift.AFTER
	))
	private void openblocks$onRenderWorldPass(int pass, float partialTicks, long finishTimeNano, CallbackInfo ci) {
		SkyBlockRenderer.INSTANCE.preTerrainRenderHook();
	}

	@Inject(method = "renderWorldPass", at = @At(
		value = "INVOKE",
		target = "Lnet/minecraft/client/renderer/texture/ITextureObject;restoreLastBlurMipmap()V",
		ordinal = 1,
		shift = At.Shift.AFTER
	))
	private void openblocks$renderCustomLayers(int pass, float partialTicks, long finishTimeNano, CallbackInfo ci) {
		Minecraft mc = Minecraft.getMinecraft();
		Entity rwEntity = mc.getRenderViewEntity();
		if (rwEntity == null) return;

		if (SkyBlockRenderer.INSTANCE.preRenderLayer()) {
			mc.renderGlobal.renderBlockLayer(SkyBlockRenderer.LAYER, partialTicks, pass, rwEntity);
			mc.getTextureManager().bindTexture(TextureMap.LOCATION_BLOCKS_TEXTURE);
			SkyBlockRenderer.INSTANCE.postRenderLayer();
		}
	}
}
