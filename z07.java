package defpackage;

import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class z07 {
    public final WeakReference a;
    public final Executor b;
    public final /* synthetic */ a17 c;

    public z07(a17 a17Var, k62 k62Var, Executor executor) {
        this.c = a17Var;
        this.a = new WeakReference(k62Var);
        this.b = executor;
    }
}
