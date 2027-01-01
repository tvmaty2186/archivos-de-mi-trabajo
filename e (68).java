package com.moloco.sdk.acm.db;

import defpackage.bh7;
import defpackage.c3a;
import defpackage.js1;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class e implements Callable {
    public final /* synthetic */ ArrayList a;
    public final /* synthetic */ f b;

    public e(f fVar, ArrayList arrayList) {
        this.b = fVar;
        this.a = arrayList;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        StringBuilder sbN = js1.n("DELETE FROM events WHERE id IN (");
        ArrayList arrayList = this.a;
        bh7.d(arrayList.size(), sbN);
        sbN.append(")");
        String string = sbN.toString();
        MetricsDb_Impl metricsDb_Impl = this.b.a;
        c3a c3aVarCompileStatement = metricsDb_Impl.compileStatement(string);
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 1;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            c3aVarCompileStatement.e(i3, ((Long) obj).longValue());
            i3++;
        }
        metricsDb_Impl.beginTransaction();
        try {
            c3aVarCompileStatement.x();
            metricsDb_Impl.setTransactionSuccessful();
            return Unit.a;
        } finally {
            metricsDb_Impl.endTransaction();
        }
    }
}
