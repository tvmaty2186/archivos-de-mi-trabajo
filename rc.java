package defpackage;

import android.os.Handler;
import android.util.SparseArray;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.LifecycleEventObserver;
import com.crazymaple.common.base.AppConfig;
import com.newleaf.app.android.victor.ad.f;
import com.newleaf.app.android.victor.ad.i;
import com.tapjoy.Tapjoy;
import defpackage.qc;
import defpackage.rv;
import java.util.LinkedHashSet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class rc implements LifecycleEventObserver {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;

    public /* synthetic */ rc(int i2, int i3) {
        this.a = i3;
        this.b = i2;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(final ds5 ds5Var, Lifecycle$Event lifecycle$Event) {
        Handler mainHandler;
        int i2 = this.a;
        final int i3 = this.b;
        ds5Var.getClass();
        lifecycle$Event.getClass();
        switch (i2) {
            case 0:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    LinkedHashSet linkedHashSet = f.a;
                    f.k(new Function0() { // from class: com.newleaf.app.android.victor.ad.b
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            ds5Var.getLifecycle().c(this);
                            LinkedHashSet linkedHashSet2 = f.a;
                            int i4 = i3;
                            linkedHashSet2.remove(Integer.valueOf(i4));
                            LinkedHashSet linkedHashSet3 = f.a;
                            qc qcVar = f.e;
                            if (qcVar != null && qcVar.b == i4) {
                                rv.S("AdJoeOfferWallManager", "Activity ON_DESTROY cancel AdJoe task, activityHash=" + i4 + ", requestId=" + qcVar.a);
                                if (((kotlinx.coroutines.d) qcVar.d).isActive()) {
                                    f.c(qcVar, AdJoeOfferWallManager$ShowResult.ACTIVITY_DESTROYED, "activity destroy");
                                }
                                f.b(qcVar);
                                f.d(qcVar, true);
                            }
                            return Unit.a;
                        }
                    });
                }
                break;
            default:
                if (lifecycle$Event == Lifecycle$Event.ON_DESTROY) {
                    SparseArray sparseArray = rc7.a;
                    i iVar = (i) sparseArray.get(i3);
                    if (iVar != null) {
                        xw5 xw5Var = iVar.f;
                        if (xw5Var != null) {
                            xw5Var.dismiss();
                        }
                        iVar.f = null;
                        pc7 pc7Var = iVar.d;
                        if (pc7Var != null && (mainHandler = AppConfig.INSTANCE.getMainHandler()) != null) {
                            mainHandler.removeCallbacks(pc7Var);
                        }
                        iVar.d = null;
                        iVar.e = null;
                    }
                    sparseArray.remove(i3);
                    Tapjoy.setUserID(xxa.a.A(), null);
                }
                break;
        }
    }
}
