package defpackage;

import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class ca4 extends qr5 {
    public static final ca4 b = new ca4();
    public static final ba4 c = new ba4();

    @Override // defpackage.qr5
    public final void a(LifecycleObserver lifecycleObserver) {
        if (!(lifecycleObserver instanceof e92)) {
            throw new IllegalArgumentException((lifecycleObserver + " must implement androidx.lifecycle.DefaultLifecycleObserver.").toString());
        }
        e92 e92Var = (e92) lifecycleObserver;
        ba4 ba4Var = c;
        e92Var.onCreate(ba4Var);
        e92Var.onStart(ba4Var);
        e92Var.onResume(ba4Var);
    }

    @Override // defpackage.qr5
    public final Lifecycle$State b() {
        return Lifecycle$State.RESUMED;
    }

    public final String toString() {
        return "coil.request.GlobalLifecycle";
    }

    @Override // defpackage.qr5
    public final void c(LifecycleObserver lifecycleObserver) {
    }
}
