package defpackage;

import android.graphics.RectF;
import android.graphics.RuntimeShader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class rk0 extends RuntimeShader {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk0(RectF rectF, int[] iArr) {
        super("\n            layout(color) uniform vec4 c00; // top-left\n            layout(color) uniform vec4 c10; // top-right\n            layout(color) uniform vec4 c01; // bottom-left\n            layout(color) uniform vec4 c11; // bottom-right\n            uniform float w;\n            uniform float h;\n            \n            half4 main(float2 p) {\n                float u = clamp(p.x / max(w, 1.0), 0.0, 1.0);\n                float v = clamp(p.y / max(h, 1.0), 0.0, 1.0);\n                vec4 col = (1.0 - u) * (1.0 - v) * c00\n                         + u * (1.0 - v) * c10\n                         + (1.0 - u) * v * c01\n                         + u * v * c11;\n                return half4(col);\n            }\n            ");
        rectF.getClass();
        setFloatUniform("w", rectF.width());
        setFloatUniform("h", rectF.height());
        setColorUniform("c00", iArr[0]);
        setColorUniform("c10", iArr[1]);
        setColorUniform("c01", iArr[2]);
        setColorUniform("c11", iArr[3]);
    }
}
