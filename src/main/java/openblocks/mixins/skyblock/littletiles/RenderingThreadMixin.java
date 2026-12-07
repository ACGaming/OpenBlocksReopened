package openblocks.mixins.skyblock.littletiles;

import com.creativemd.littletiles.client.render.cache.RenderingThread;
import com.creativemd.littletiles.client.render.tile.LittleRenderBox;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collections;
import java.util.List;

@Mixin(value = RenderingThread.class, remap = false)
public class RenderingThreadMixin {
	@ModifyExpressionValue(method = "run", at = @At(
		value = "INVOKE",
		target = "Lcom/creativemd/littletiles/client/render/cache/LayeredRenderBoxCache;get(Lnet/minecraft/util/BlockRenderLayer;)Ljava/util/List;",
		ordinal = 0
	))
	private List<LittleRenderBox> openblocks$fixCustomLayerNPE(List<LittleRenderBox> original) {
		return original == null ? Collections.emptyList() : original;
	}
}
