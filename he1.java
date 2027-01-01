package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.manager.p;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class he1 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ ds5 b;

    public /* synthetic */ he1(ds5 ds5Var, int i2) {
        this.a = i2;
        this.b = ds5Var;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        ds5 ds5Var2 = this.b;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        switch (i2) {
            case 0:
                try {
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        p.f = false;
                        ds5Var2.getLifecycle().c(this);
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
                break;
            default:
                try {
                    if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                        p.f = false;
                        ds5Var2.getLifecycle().c(this);
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                    return;
                }
                break;
        }
    }
}
