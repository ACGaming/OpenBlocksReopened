package openblocks.mixins.skyblock.littletiles;

import com.creativemd.littletiles.common.tile.LittleTile;
import net.minecraft.block.Block;
import net.minecraft.util.BlockRenderLayer;
import openblocks.common.block.BlockSky;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = LittleTile.class, remap = false)
public class LittleTileMixin {
	@Shadow
	private Block block;

	@Inject(method = "shouldBeRenderedInLayer", at = @At("HEAD"), cancellable = true)
	private void openblocks$renderSkyBlocksAsSolid(BlockRenderLayer layer, CallbackInfoReturnable<Boolean> cir) {
    	if (block instanceof BlockSky) {
			cir.setReturnValue(layer == BlockRenderLayer.SOLID);
		}
	}
}
