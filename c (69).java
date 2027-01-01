package androidx.work.impl.constraints;

import defpackage.abc;
import defpackage.de7;
import defpackage.evb;
import defpackage.ki1;
import defpackage.ns1;
import defpackage.vy5;
import defpackage.yh5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    public static final long a;
    public static final /* synthetic */ int b = 0;

    static {
        vy5.e("WorkConstraintsTracker");
        a = 1000L;
    }

    public static final yh5 a(b bVar, evb evbVar, ns1 ns1Var, de7 de7Var) {
        bVar.getClass();
        ns1Var.getClass();
        de7Var.getClass();
        yh5 yh5VarA = kotlinx.coroutines.c.a();
        ki1.C(abc.b(ns1Var.plus(yh5VarA)), null, null, new WorkConstraintsTrackerKt$listen$1(bVar, evbVar, de7Var, null), 3);
        return yh5VarA;
    }
}
