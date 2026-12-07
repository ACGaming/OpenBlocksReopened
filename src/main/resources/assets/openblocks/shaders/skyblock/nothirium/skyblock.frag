#version 120

uniform sampler2D skyboxTexture;

varying vec4 vScreenUV;

void main() {
    gl_FragColor = vec4(texture2DProj(skyboxTexture, vScreenUV).rgb, 1.0);
}
