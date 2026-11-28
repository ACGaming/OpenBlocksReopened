package openblocks.client.renderer.skyblock;

import net.minecraft.client.resources.IResourceManager;
import openblocks.OpenBlocks;
import openmods.renderer.shaders.ShaderProgram;
import openmods.renderer.shaders.ShaderProgramBuilder;
import org.lwjgl.opengl.GL20;

public final class VanillaSkyBlockRenderer extends SkyBlockRenderer {
	private ShaderProgram shader;

	@Override
	public void onResourceManagerReload(IResourceManager resources) {
		super.onResourceManagerReload(resources);
		if (shader != null) shader.destroy();
		shader = null;
		if (!isActive()) return;

		ShaderProgramBuilder builder = new ShaderProgramBuilder();
		builder.addShader(OpenBlocks.location("shaders/skyblock/minecraft/skyblock.vert"), GL20.GL_VERTEX_SHADER);
		builder.addShader(OpenBlocks.location("shaders/skyblock/minecraft/skyblock.frag"), GL20.GL_FRAGMENT_SHADER);
		shader = builder.build();
	}

	@Override
	public boolean preRenderLayer() {
		if (!super.preRenderLayer()) return false;
		shader.bind();
		shader.uniform1i("skyboxTexture", 0);
		shader.uniform2f("screenSize", skyFb.framebufferWidth, skyFb.framebufferHeight);
		return true;
	}

	@Override
	public void postRenderLayer() {
		shader.release();
	}
}
