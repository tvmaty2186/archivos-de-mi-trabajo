package com.moloco.sdk.acm.db;

import defpackage.c3a;
import defpackage.mvb;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d implements Callable {
    public final /* synthetic */ f a;

    public d(f fVar) {
        this.a = fVar;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        f fVar = this.a;
        mvb mvbVar = fVar.d;
        c3a c3aVarA = mvbVar.a();
        MetricsDb_Impl metricsDb_Impl = fVar.a;
        metricsDb_Impl.beginTransaction();
        try {
            c3aVarA.x();
            metricsDb_Impl.setTransactionSuccessful();
            return Unit.a;
        } finally {
            metricsDb_Impl.endTransaction();
            mvbVar.c(c3aVarA);
        }
    }
}
