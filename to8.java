package defpackage;

import androidx.compose.runtime.InvalidationResult;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class to8 {
    public int a;
    public am1 b;
    public ek c;
    public Function2 d;
    public int e;
    public qr6 f;
    public sr6 g;

    public to8(am1 am1Var) {
        this.b = am1Var;
    }

    public final boolean a() {
        if (this.b != null) {
            ek ekVar = this.c;
            if (ekVar != null ? ekVar.a() : false) {
                return true;
            }
        }
        return false;
    }

    public final InvalidationResult b(Object obj) {
        InvalidationResult invalidationResultO;
        am1 am1Var = this.b;
        return (am1Var == null || (invalidationResultO = am1Var.o(this, obj)) == null) ? InvalidationResult.IGNORED : invalidationResultO;
    }

    public final void c() {
        am1 am1Var = this.b;
        if (am1Var != null) {
            am1Var.o = true;
        }
        this.b = null;
        this.f = null;
        this.g = null;
    }

    public final void d(boolean z) {
        int i2 = this.a;
        if (z) {
            this.a = i2 | 32;
        } else {
            this.a = i2 & (-33);
        }
    }
}
