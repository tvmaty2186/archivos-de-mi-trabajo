package defpackage;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.newleaf.app.android.victor.paylib.a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class pc8 implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ a b;

    public /* synthetic */ pc8(a aVar, int i2) {
        this.a = i2;
        this.b = aVar;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        int i2 = this.a;
        a aVar = this.b;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        switch (i2) {
            case 0:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    try {
                        xw5 xw5Var = aVar.j;
                        if (xw5Var != null) {
                            xw5Var.dismiss();
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    aVar.c = null;
                    aVar.j = null;
                    aVar.a = null;
                    aVar.d = null;
                    ds5Var.getLifecycle().c(this);
                }
                break;
            case 1:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    try {
                        xw5 xw5Var2 = aVar.j;
                        if (xw5Var2 != null) {
                            xw5Var2.dismiss();
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    aVar.c = null;
                    aVar.j = null;
                    aVar.a = null;
                    aVar.d = null;
                    ds5Var.getLifecycle().c(this);
                }
                break;
            default:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    try {
                        xw5 xw5Var3 = aVar.j;
                        if (xw5Var3 != null) {
                            xw5Var3.dismiss();
                        }
                    } catch (Exception e3) {
                        e3.printStackTrace();
                    }
                    aVar.c = null;
                    aVar.j = null;
                    aVar.a = null;
                    aVar.d = null;
                    ds5Var.getLifecycle().c(this);
                }
                break;
        }
    }
}
