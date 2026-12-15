#version 150 core

in vec2 v_texCoord;
in vec4 v_color;
out vec4 fragColor;

uniform sampler2D u_texture;   // current frame
uniform sampler2D u_previous;  // previous frame (motion trails)
uniform float u_strength;      // 1-5x
uniform float u_time;

void main() {
    vec4 current = texture(u_texture, v_texCoord) * v_color;

    // Slight offset based on time + strength for a motion-trail look
    vec2 offset = vec2(sin(u_time) * 0.0015 * u_strength, cos(u_time * 0.7) * 0.0015 * u_strength);
    vec4 previous = texture(u_previous, v_texCoord + offset);

    float mixAmount = clamp((u_strength - 1.0) / 4.0, 0.0, 1.0) * 0.55;
    fragColor = mix(current, previous, mixAmount);
    fragColor.a = 1.0;
}
