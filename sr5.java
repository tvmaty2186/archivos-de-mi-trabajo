package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.a;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.c;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class sr5 extends a implements LifecycleEventObserver {
    public final qr5 a;
    public final CoroutineContext b;

    public sr5(qr5 qr5Var, CoroutineContext coroutineContext) {
        coroutineContext.getClass();
        this.a = qr5Var;
        this.b = coroutineContext;
        if (qr5Var.b() == Lifecycle$State.DESTROYED) {
            c.c(coroutineContext);
        }
    }

    @Override // defpackage.ws1
    /* JADX INFO: renamed from: getCoroutineContext */
    public final CoroutineContext getA() {
        return this.b;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        ds5Var.getClass();
        lifecycle$Event.getClass();
        qr5 qr5Var = this.a;
        if (qr5Var.b().compareTo(Lifecycle$State.DESTROYED) <= 0) {
            qr5Var.c(this);
            c.c(this.b);
        }
    }
}
