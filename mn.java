package defpackage;

import android.os.SystemClock;
import androidx.compose.runtime.snapshots.d;
import com.newleaf.app.android.victor.cmsrn.engine.c;
import com.newleaf.app.android.victor.manager.q;
import com.newleaf.app.android.victor.view.floatview.Test3WatchTaskFloatChildView;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class mn implements ir3 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mn(Object obj, int i2) {
        this.a = i2;
        this.b = obj;
    }

    @Override // defpackage.ir3
    public final Object emit(Object obj, Continuation continuation) {
        Test3WatchTaskFloatChildView test3WatchTaskFloatChildView;
        switch (this.a) {
            case 0:
                ((zr6) this.b).setValue(Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                break;
            case 1:
                e35 e35Var = (e35) obj;
                d dVar = (d) this.b;
                if (e35Var instanceof bl4) {
                    dVar.add(e35Var);
                } else if (e35Var instanceof cl4) {
                    dVar.remove(((cl4) e35Var).a);
                } else if (e35Var instanceof ot3) {
                    dVar.add(e35Var);
                } else if (e35Var instanceof pt3) {
                    dVar.remove(((pt3) e35Var).a);
                } else if (e35Var instanceof f68) {
                    dVar.add(e35Var);
                } else if (e35Var instanceof g68) {
                    dVar.remove(((g68) e35Var).a);
                } else if (e35Var instanceof e68) {
                    dVar.remove(((e68) e35Var).a);
                }
                break;
            case 2:
                ((Boolean) obj).getClass();
                c cVar = (c) this.b;
                au0 au0Var = (au0) cVar.b.getValue();
                if (au0Var != null) {
                    yzb.F("rn_fcp", b.k(b.h(new Pair("bundleName", au0Var.b()), new Pair("bundleVersion", au0Var.c)), t76.c(new Pair("cost", Long.valueOf(SystemClock.elapsedRealtime() - cVar.d)))));
                }
                break;
            case 3:
                float fFloatValue = ((Number) obj).floatValue();
                Lazy lazy = q.a;
                boolean zH = q.h();
                com.newleaf.app.android.victor.view.floatview.c cVar2 = (com.newleaf.app.android.victor.view.floatview.c) this.b;
                if (zH) {
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView2 = cVar2.m;
                    if (test3WatchTaskFloatChildView2 != null) {
                        test3WatchTaskFloatChildView2.n(100.0f);
                    }
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView3 = cVar2.m;
                    if (test3WatchTaskFloatChildView3 != null) {
                        test3WatchTaskFloatChildView3.k();
                    }
                } else {
                    Test3WatchTaskFloatChildView test3WatchTaskFloatChildView4 = cVar2.m;
                    if (test3WatchTaskFloatChildView4 != null) {
                        test3WatchTaskFloatChildView4.n(fFloatValue);
                    }
                    q.m();
                }
                if (q.c() && (test3WatchTaskFloatChildView = cVar2.m) != null) {
                    test3WatchTaskFloatChildView.h();
                }
                if (cVar2.j == 0) {
                    cVar2.j = System.currentTimeMillis();
                    zy5 zy5Var = zy5.a;
                }
                long jCurrentTimeMillis = System.currentTimeMillis() - cVar2.j;
                if (jCurrentTimeMillis > 500) {
                    cVar2.j = System.currentTimeMillis();
                    if (jCurrentTimeMillis < 1000) {
                        cVar2.b(jCurrentTimeMillis);
                    }
                }
                break;
            default:
                ((hn6) this.b).a.setValue(Float.valueOf(((Number) obj).floatValue()));
                break;
        }
        return Unit.a;
    }
}
