package openblocks.client.renderer.skyblock;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.OpenGlHelper;
import net.minecraft.client.resources.IResourceManager;
import net.minecraft.client.resources.IResourceManagerReloadListener;
import net.minecraft.client.shader.Framebuffer;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fml.client.FMLClientHandler;
import openblocks.Config;
import openmods.Log;
import openmods.mixins.Mods;
import openmods.reflection.MethodAccess;
import openmods.reflection.MethodAccess.Function0;
import openmods.utils.render.FramebufferBlitter;

public abstract class SkyBlockRenderer implements IResourceManagerReloadListener {
	public static final int INITIAL_BUFFER_SIZE = 131072;

	public static final SkyBlockRenderer INSTANCE = createRenderer();
	public static final BlockRenderLayer LAYER = getSkyBlockRenderLayer();

	private static SkyBlockRenderer createRenderer() {
		if (Mods.CELERITAS.loaded()) return new CeleritasSkyBlockRenderer();
		if (Mods.NOTHIRIUM.loaded()) return new NothiriumSkyBlockRenderer();
		return new VanillaSkyBlockRenderer();
	}

	private static BlockRenderLayer getSkyBlockRenderLayer() {
		try {
			return BlockRenderLayer.valueOf("SKY_BLOCK");
		} catch (IllegalArgumentException e) {
			return null;
		}
	}

	protected Framebuffer skyFb;
	private boolean isActive;

	public final boolean isActive() {
		return isActive;
	}

	@Override
	public void onResourceManagerReload(IResourceManager resourceManager) {
		isActive = checkActivationConditions();
	}

	private static boolean checkActivationConditions() {
		if (!Config.renderSkyBlocks) {
			Log.info("SkyBlock rendering disabled by config");
			return false;
		}

		if (LAYER == null) {
			Log.severe("SkyBlock rendering is enabled, but the sky block custom render layer failed to inject!");
			return false;
		}

		if (FMLClientHandler.instance().hasOptifine() && optifineShadersEnabled()) {
			if (Config.skyBlocksOptifineOverride) {
				Log.warn("Optifine detected: skyblocks + shaders may hang your game");
			} else {
				Log.info("Disabled due to Optifine shaders (use `optifineOverride` config to override)");
				return false;
			}
		}

		if (!OpenGlHelper.isFramebufferEnabled()) {
			Log.info("Framebuffer not enabled");
			return false;
		}

		if (!FramebufferBlitter.INSTANCE.isValid()) {
			Log.info("Framebuffer blit not enabled");
			return false;
		}

		return true;
	}

	private static boolean optifineShadersEnabled() {
		try {
			final Class<?> config = Class.forName("Config");
			final Function0<Boolean> isShaders = MethodAccess.create(boolean.class, config, "isShaders");
			return isShaders.call(null);
		} catch (Exception e) {
			Log.info(e, "Failed to read Optifine config");
		}

		// can't tell, assume the worst
		return true;
	}

	public void preTerrainRenderHook() {
		if (!isActive) return;
		final Framebuffer fb = Minecraft.getMinecraft().getFramebuffer();

		if (skyFb == null) {
			skyFb = new Framebuffer(fb.framebufferWidth, fb.framebufferHeight, false);
		} else if (skyFb.framebufferWidth != fb.framebufferWidth || skyFb.framebufferHeight != fb.framebufferHeight) {
			skyFb.createBindFramebuffer(fb.framebufferWidth, fb.framebufferHeight);
		}

		FramebufferBlitter.INSTANCE.blitFramebuffer(fb, skyFb);

		fb.bindFramebuffer(false);
	}

	public boolean preRenderLayer() {
		if (!isActive || skyFb == null) return false;
		GlStateManager.setActiveTexture(OpenGlHelper.defaultTexUnit);
		skyFb.bindFramebufferTexture();
		return true;
	}

	public void postRenderLayer() {

	}
}
