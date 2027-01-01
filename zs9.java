package defpackage;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class zs9 implements bo3 {
    public final float a;
    public final Object b;

    public zs9(Object obj, float f) {
        this.a = f;
        this.b = obj;
    }

    @Override // defpackage.eo
    public final d1b a(ah6 ah6Var) {
        ah6Var.getClass();
        Object obj = this.b;
        lo loVar = obj == null ? null : (lo) ((Function1) ah6Var.b).invoke(obj);
        float f = this.a;
        mo x68Var = loVar != null ? new x68(loVar, f) : new ph6(f);
        gb6 gb6Var = new gb6();
        gb6Var.a = new ve9(x68Var);
        return gb6Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zs9)) {
            return false;
        }
        zs9 zs9Var = (zs9) obj;
        return zs9Var.a == this.a && Intrinsics.b(zs9Var.b, this.b);
    }

    public final int hashCode() {
        Object obj = this.b;
        return Float.hashCode(this.a) + js1.a(1.0f, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }
}
