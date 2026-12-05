package openblocks.mixins.skyblock.minecraft;

import net.minecraft.util.BlockRenderLayer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Arrays;

@Mixin(value = BlockRenderLayer.class, priority = 100)
public class BlockRenderLayerMixin {
	@Final
	@Mutable
	@Shadow(aliases = { "$VALUES", "ENUM$VALUES" })
	private static BlockRenderLayer[] $VALUES;

	static {
		int ordinal = $VALUES.length;
		BlockRenderLayer[] extended = Arrays.copyOf($VALUES, ordinal + 1);
		extended[ordinal] = openblocks$invokeInit("SKY_BLOCK", ordinal, "Sky Block");
		$VALUES = extended;
	}

	@Invoker("<init>")
	@SuppressWarnings("SameParameterValue")
	private static BlockRenderLayer openblocks$invokeInit(String internalName, int internalId, String layerName) {
		throw new AssertionError();
	}
}
