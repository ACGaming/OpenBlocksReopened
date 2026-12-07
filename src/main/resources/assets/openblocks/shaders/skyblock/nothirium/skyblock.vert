#version 110

uniform mat4 u_ModelViewProjectionMatrix;

attribute vec3 a_Pos;
attribute vec3 a_Offset;

varying vec4 vScreenUV;

void main() {
    gl_Position = u_ModelViewProjectionMatrix * vec4(a_Pos + a_Offset, 1.0);
    vScreenUV = vec4((gl_Position.xy + gl_Position.ww) * 0.5, 0.0, gl_Position.w);
}
