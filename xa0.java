package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public final class xa0 implements oz0 {
    public final wa0[] a;

    public xa0(wa0[] wa0VarArr) {
        this.a = wa0VarArr;
    }

    @Override // defpackage.oz0
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (wa0 wa0Var : this.a) {
            dx2 dx2Var = wa0Var.f4474i;
            if (dx2Var == null) {
                Intrinsics.h("handle");
                throw null;
            }
            dx2Var.dispose();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.a + ']';
    }
}
