package defpackage;

import android.os.Handler;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class dj5 implements LifecycleEventObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        cj5 cj5Var;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        if (lifecycle$Event != Lifecycle$Event.ON_STOP || (cj5Var = k05.g) == null) {
            return;
        }
        opb opbVar = cj5Var.b;
        aj5 aj5Var = new aj5(cj5Var, 0);
        opbVar.getClass();
        ((Handler) opbVar.b).post(aj5Var);
    }
}
