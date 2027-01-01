package defpackage;

import androidx.activity.b;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xd7 implements LifecycleEventObserver, wz0 {
    public final qr5 a;
    public final vd7 b;
    public yd7 c;
    public final /* synthetic */ b d;

    public xd7(b bVar, qr5 qr5Var, vd7 vd7Var) {
        vd7Var.getClass();
        this.d = bVar;
        this.a = qr5Var;
        this.b = vd7Var;
        qr5Var.a(this);
    }

    @Override // defpackage.wz0
    public final void cancel() {
        this.a.c(this);
        vd7 vd7Var = this.b;
        vd7Var.getClass();
        vd7Var.b.remove(this);
        yd7 yd7Var = this.c;
        if (yd7Var != null) {
            yd7Var.cancel();
        }
        this.c = null;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event == Lifecycle$Event.ON_START) {
            this.c = this.d.b(this.b);
            return;
        }
        if (lifecycle$Event != Lifecycle$Event.ON_STOP) {
            if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                cancel();
            }
        } else {
            yd7 yd7Var = this.c;
            if (yd7Var != null) {
                yd7Var.cancel();
            }
        }
    }
}
