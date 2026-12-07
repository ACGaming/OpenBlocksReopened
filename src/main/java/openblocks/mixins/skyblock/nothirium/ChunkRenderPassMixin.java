package openblocks.mixins.skyblock.nothirium;

import meldexun.nothirium.api.renderer.chunk.ChunkRenderPass;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.Arrays;

@Mixin(value = ChunkRenderPass.class, remap = false, priority = 100)
public class ChunkRenderPassMixin {
	@Final
	@Mutable
	@Shadow(aliases = { "$VALUES", "ENUM$VALUES" })
	private static ChunkRenderPass[] $VALUES;

	@Shadow
	@Final
	@Mutable
	public static ChunkRenderPass[] ALL;

	static {
		int ordinal = $VALUES.length;
		ChunkRenderPass[] extended = Arrays.copyOf($VALUES, ordinal + 1);
		extended[ordinal] = openblocks$invokeInit("SKY_BLOCK", ordinal);
		$VALUES = extended;
		ALL = $VALUES;
	}

	@Invoker("<init>")
	@SuppressWarnings("SameParameterValue")
	private static ChunkRenderPass openblocks$invokeInit(String internalName, int internalId) {
		throw new AssertionError();
	}
}

