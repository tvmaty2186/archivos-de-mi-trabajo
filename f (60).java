package com.moloco.sdk.acm.db;

import com.facebook.l;
import defpackage.c3a;
import defpackage.df2;
import defpackage.mvb;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f {
    public final MetricsDb_Impl a;
    public final df2 b;
    public final l c = new l(12);
    public final mvb d;

    public f(MetricsDb_Impl metricsDb_Impl) {
        this.a = metricsDb_Impl;
        this.b = new df2(this, metricsDb_Impl, 3);
        new df2(this, metricsDb_Impl, 4);
        new mvb(metricsDb_Impl, 1);
        this.d = new mvb(metricsDb_Impl, 2);
    }

    public final void a(a aVar) {
        MetricsDb_Impl metricsDb_Impl = this.a;
        metricsDb_Impl.assertNotSuspendingTransaction();
        metricsDb_Impl.beginTransaction();
        try {
            df2 df2Var = this.b;
            c3a c3aVarA = df2Var.a();
            try {
                df2Var.d(c3aVarA, aVar);
                c3aVarA.i0();
                df2Var.c(c3aVarA);
                metricsDb_Impl.setTransactionSuccessful();
                metricsDb_Impl.endTransaction();
            } catch (Throwable th) {
                df2Var.c(c3aVarA);
                throw th;
            }
        } catch (Throwable th2) {
            metricsDb_Impl.endTransaction();
            throw th2;
        }
    }
}
