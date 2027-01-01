package defpackage;

import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class lh6 {
    public final qr5 a;
    public LifecycleEventObserver b;

    public lh6(qr5 qr5Var, LifecycleEventObserver lifecycleEventObserver) {
        this.a = qr5Var;
        this.b = lifecycleEventObserver;
        qr5Var.a(lifecycleEventObserver);
    }

    public final void a() {
        this.a.c(this.b);
        this.b = null;
    }
}
