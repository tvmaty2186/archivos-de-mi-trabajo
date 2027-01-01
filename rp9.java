package defpackage;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class rp9 extends ss0 {
    public final long a;

    public rp9(long j) {
        this.a = j;
    }

    @Override // defpackage.ss0
    public final void a(float f, long j, b17 b17Var) {
        b17Var.f(1.0f);
        long jA = this.a;
        if (f != 1.0f) {
            jA = kd1.a(jA, kd1.c(jA) * f);
        }
        b17Var.h(jA);
        if (((Shader) b17Var.d) != null) {
            b17Var.d = null;
            Paint paint = (Paint) b17Var.c;
            paint.getClass();
            paint.setShader(null);
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof rp9) {
            return kd1.b(this.a, ((rp9) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = kd1.j;
        ipa ipaVar = jpa.b;
        return Long.hashCode(this.a);
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) kd1.h(this.a)) + ')';
    }
}
