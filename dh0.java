package defpackage;

import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes9.dex */
public abstract class dh0 implements h8a {
    public final void c(Runnable runnable, boolean z) {
        qz0 qz0Var = runnable instanceof qz0 ? (qz0) runnable : null;
        if (qz0Var != null) {
            try {
                qz0Var.a(z);
                Unit unit = Unit.a;
            } catch (Throwable unused) {
            }
        }
        try {
            d(runnable);
            Unit unit2 = Unit.a;
        } catch (Throwable unused2) {
        }
    }

    public abstract void d(Runnable runnable);

    public abstract void e(Runnable runnable, long j);
}
