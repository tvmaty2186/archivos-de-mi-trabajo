package com.moloco.sdk.internal.ilrd;

import android.content.Context;
import com.google.protobuf.Internal;
import com.moloco.sdk.internal.MolocoLogger;
import defpackage.ft6;
import defpackage.uq1;
import defpackage.yt9;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m {
    public final uq1 a;
    public final a b;
    public final Lazy c;
    public final Set d = Collections.synchronizedSet(new LinkedHashSet());
    public yt9 e;

    public m(uq1 uq1Var, Context context, a aVar, Internal.ListAdapter listAdapter) {
        this.a = uq1Var;
        this.b = aVar;
        this.c = kotlin.a.b(new ft6(listAdapter, 29, context, this));
    }

    public final com.moloco.sdk.internal.services.bidtoken.providers.o a() {
        a aVar = this.b;
        synchronized (aVar) {
            aVar.c();
            aVar.m.a(aVar.d, new IlrdEventsRepository$g(aVar, null));
        }
        f fVar = aVar.q;
        if (fVar != null) {
            c cVarB = fVar.b();
            return new com.moloco.sdk.internal.services.bidtoken.providers.o(fVar.c(), fVar.d, cVarB.a, cVarB.b, cVarB.c, cVarB.d, cVarB.e, cVarB.f);
        }
        MolocoLogger.warn$default(MolocoLogger.INSTANCE, "IlrdService", "provideDataForBidToken() Session is null", null, false, 12, null);
        return null;
    }
}
