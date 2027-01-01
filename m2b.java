package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m2b implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ yt9 b;

    public /* synthetic */ m2b(yt9 yt9Var, int i2) {
        this.a = i2;
        this.b = yt9Var;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        yt9 yt9Var = this.b;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        switch (i2) {
            case 0:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    yt9Var.h(null);
                }
                break;
            case 1:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    yt9Var.h(null);
                }
                break;
            default:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    yt9Var.h(null);
                }
                break;
        }
    }
}
