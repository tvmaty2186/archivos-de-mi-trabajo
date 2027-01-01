package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class f59 implements LifecycleEventObserver, AutoCloseable {
    public final String a;
    public final e59 b;
    public boolean c;

    public f59(String str, e59 e59Var) {
        this.a = str;
        this.b = e59Var;
    }

    public final void a(n59 n59Var, qr5 qr5Var) {
        n59Var.getClass();
        qr5Var.getClass();
        if (this.c) {
            j2b.h("Already attached to lifecycleOwner");
            return;
        }
        this.c = true;
        qr5Var.a(this);
        n59Var.c(this.a, (ek1) this.b.b.f);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
            this.c = false;
            ds5Var.getLifecycle().c(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
