#version 330 core

#ifdef LEGACY
#extension GL_EXT_gpu_shader4 : require
#define texelFetch texelFetch2D
#endif

uniform sampler2D u_BlockTex;

#ifndef LEGACY
out vec4 fragColor;
#else
#define fragColor gl_FragColor
#endif

void main() {
    fragColor = vec4(texelFetch(u_BlockTex, ivec2(gl_FragCoord.xy), 0).rgb, 1.0);
}
