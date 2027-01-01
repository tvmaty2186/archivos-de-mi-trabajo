package androidx.lifecycle;

import defpackage.aa4;
import defpackage.b46;
import defpackage.ds5;
import defpackage.j2a;
import defpackage.ki1;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.qr5;
import defpackage.rv;
import defpackage.sr5;
import defpackage.v10;
import defpackage.yg4;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.f;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final sr5 a(ds5 ds5Var) {
        sr5 sr5Var;
        yg4 yg4Var;
        ds5Var.getClass();
        qr5 lifecycle = ds5Var.getLifecycle();
        lifecycle.getClass();
        aa4 aa4Var = lifecycle.a;
        do {
            sr5 sr5Var2 = (sr5) ((AtomicReference) aa4Var.b).get();
            if (sr5Var2 != null) {
                return sr5Var2;
            }
            j2a j2aVarB = rv.b();
            pa2 pa2Var = ow2.a;
            yg4Var = b46.a;
            sr5Var = new sr5(lifecycle, f.plus(j2aVarB, yg4Var.e));
        } while (!v10.w((AtomicReference) aa4Var.b, sr5Var));
        ki1.C(sr5Var, yg4Var.e, null, new LifecycleCoroutineScopeImpl$register$1(sr5Var, null), 2);
        return sr5Var;
    }
}
