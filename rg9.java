package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class rg9 extends ss0 {
    public Shader a;
    public long b = mm9.c;

    @Override // defpackage.ss0
    public final void a(float f, long j, b17 b17Var) {
        Paint paint = (Paint) b17Var.c;
        Shader shaderB = this.a;
        if (shaderB == null || !mm9.a(this.b, j)) {
            shaderB = b(j);
            this.a = shaderB;
            this.b = j;
        }
        paint.getClass();
        long jB = in7.b(paint.getColor());
        long j2 = kd1.b;
        if (!kd1.b(jB, j2)) {
            b17Var.h(j2);
        }
        if (!Intrinsics.b((Shader) b17Var.d, shaderB)) {
            b17Var.d = shaderB;
            paint.getClass();
            paint.setShader(shaderB);
        }
        paint.getClass();
        if (paint.getAlpha() / 255.0f == f) {
            return;
        }
        b17Var.f(f);
    }

    public abstract Shader b(long j);
}
