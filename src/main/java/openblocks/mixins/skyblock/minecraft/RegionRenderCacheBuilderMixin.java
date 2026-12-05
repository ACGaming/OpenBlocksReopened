package openblocks.mixins.skyblock.minecraft;

import net.minecraft.client.renderer.BufferBuilder;
import net.minecraft.client.renderer.RegionRenderCacheBuilder;
import openblocks.client.renderer.skyblock.SkyBlockRenderer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(RegionRenderCacheBuilder.class)
public class RegionRenderCacheBuilderMixin {
	@Shadow
	@Final
	private BufferBuilder[] worldRenderers;

	@Inject(method = "<init>", at = @At("RETURN"))
	private void openblocks$injectCustomLayerBuffers(CallbackInfo ci) {
		int ordinal = SkyBlockRenderer.LAYER.ordinal();
		this.worldRenderers[ordinal] = new BufferBuilder(SkyBlockRenderer.INITIAL_BUFFER_SIZE);
	}
}
