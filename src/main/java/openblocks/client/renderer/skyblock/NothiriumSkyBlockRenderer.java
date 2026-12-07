package openblocks.client.renderer.skyblock;

import meldexun.matrixutil.Matrix4f;
import meldexun.renderlib.util.GLShader;
import meldexun.renderlib.util.GLUtil;
import meldexun.renderlib.util.ResourceSupplier;
import net.minecraft.client.resources.IResourceManager;
import openblocks.OpenBlocks;
import org.lwjgl.opengl.GL20;

public final class NothiriumSkyBlockRenderer extends SkyBlockRenderer {
	private GLShader shader;

	@Override
	public void onResourceManagerReload(IResourceManager resources) {
		super.onResourceManagerReload(resources);
		if (shader != null) shader.dispose();
		shader = null;
		if (!isActive()) return;

		shader = new GLShader.Builder()
			.addShader(GL20.GL_VERTEX_SHADER, new ResourceSupplier(
				OpenBlocks.location("shaders/skyblock/nothirium/skyblock.vert")))
			.addShader(GL20.GL_FRAGMENT_SHADER, new ResourceSupplier(
				OpenBlocks.location("shaders/skyblock/nothirium/skyblock.frag")))
			.bindAttribute("a_Pos", 0)
			.bindAttribute("a_Offset", 4)
			.build(p -> GL20.glUniform1i(p.getUniform("skyboxTexture"), 0));
	}

	public void preRenderLayer(Matrix4f matrix) {
		if (!super.preRenderLayer()) return;
		shader.use();
		GLUtil.setMatrix(shader.getUniform("u_ModelViewProjectionMatrix"), matrix);
	}
}
