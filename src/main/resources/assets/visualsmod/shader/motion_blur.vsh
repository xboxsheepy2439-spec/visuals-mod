#version 150 core

in vec3 position;
in vec2 textureCoord;
in vec4 color;
in vec3 normal;
in vec2 lightmapCoords;

out vec2 v_texCoord;
out vec4 v_color;

uniform mat4 u_modelView;
uniform mat4 u_projection;

void main() {
    gl_Position = u_projection * u_modelView * vec4(position, 1.0);
    v_texCoord = textureCoord;
    v_color = color;
}
