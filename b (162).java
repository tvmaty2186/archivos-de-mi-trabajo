package com.moloco.sdk.acm.eventprocessing;

import com.facebook.l;
import com.moloco.sdk.acm.db.f;
import defpackage.ki1;
import defpackage.m55;
import defpackage.ow2;
import defpackage.pa2;
import defpackage.u82;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b {
    public final f a;
    public final l b;
    public final d c;
    public final com.moloco.sdk.acm.services.b d;

    public b(f fVar, l lVar, d dVar, com.moloco.sdk.acm.services.b bVar) {
        fVar.getClass();
        dVar.getClass();
        bVar.getClass();
        this.a = fVar;
        this.b = lVar;
        this.c = dVar;
        this.d = bVar;
    }

    public static final Object a(b bVar, String str, com.moloco.sdk.acm.db.c cVar, long j, ArrayList arrayList, SuspendLambda suspendLambda) throws Throwable {
        bVar.getClass();
        pa2 pa2Var = ow2.a;
        Object objS = ki1.S(u82.b, new i$c(str, bVar, cVar, j, arrayList, null), suspendLambda);
        return objS == m55.getCOROUTINE_SUSPENDED() ? objS : Unit.a;
    }
}
