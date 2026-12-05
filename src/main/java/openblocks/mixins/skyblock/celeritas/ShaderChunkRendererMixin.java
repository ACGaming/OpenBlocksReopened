package openblocks.mixins.skyblock.celeritas;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import openblocks.client.renderer.skyblock.CeleritasSkyBlockRenderer;
import openblocks.client.renderer.skyblock.SkyBlockRenderer;
import org.embeddedt.embeddium.impl.gl.shader.GlProgram;
import org.embeddedt.embeddium.impl.render.chunk.ShaderChunkRenderer;
import org.embeddedt.embeddium.impl.render.chunk.shader.ChunkShaderComponent;
import org.embeddedt.embeddium.impl.render.chunk.shader.ChunkShaderInterface;
import org.embeddedt.embeddium.impl.render.chunk.shader.ChunkShaderOptions;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Collections;

@Mixin(value = ShaderChunkRenderer.class, remap = false)
public abstract class ShaderChunkRendererMixin {
	@WrapMethod(method = "createShader")
	private GlProgram<ChunkShaderInterface> openblocks$useSkyBlockShader(
		String path,
		ChunkShaderOptions options,
		Operation<GlProgram<ChunkShaderInterface>> original
	) {
		if (!CeleritasSkyBlockRenderer.isSky(options.pass())) {
			return original.call(path, options);
		}
		ChunkShaderComponent.Factory<?> factory = (ctx, env) -> SkyBlockRenderer.INSTANCE::preRenderLayer;
		ChunkShaderOptions newOptions = new ChunkShaderOptions(Collections.singletonList(factory), options.pass());
		return original.call(path, newOptions);
	}

	@Definition(id = "loadShader", method = "Lorg/embeddedt/embeddium/impl/render/shader/ShaderLoader;loadShader(Lorg/embeddedt/embeddium/impl/gl/shader/ShaderType;Ljava/lang/String;Lorg/embeddedt/embeddium/impl/gl/shader/ShaderConstants;)Lorg/embeddedt/embeddium/impl/gl/shader/GlShader;")
	@Definition(id = "FRAGMENT", field = "Lorg/embeddedt/embeddium/impl/gl/shader/ShaderType;FRAGMENT:Lorg/embeddedt/embeddium/impl/gl/shader/ShaderType;")
	@Expression("loadShader(FRAGMENT, @(?), ?)")
	@ModifyExpressionValue(method = "createShader", at = @At(value = "MIXINEXTRAS:EXPRESSION"))
	private String openblocks$useSkyBlockFragShader(String original, String path, ChunkShaderOptions options) {
		return CeleritasSkyBlockRenderer.isSky(options.pass())
			   ? "openblocks:skyblock/celeritas/skyblock.frag"
			   : original;
	}
}
