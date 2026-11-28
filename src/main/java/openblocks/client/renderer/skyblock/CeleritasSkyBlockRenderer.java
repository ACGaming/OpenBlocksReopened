package openblocks.client.renderer.skyblock;

import org.embeddedt.embeddium.impl.render.chunk.terrain.TerrainRenderPass;

public final class CeleritasSkyBlockRenderer extends SkyBlockRenderer {
	public static final String DEFINE = "OPENBLOCKS_SKY_BLOCK";

	public static boolean isSky(TerrainRenderPass pass) {
		return pass.extraDefines().containsKey(DEFINE);
	}
}
