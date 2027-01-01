package com.vungle.ads.internal.signals;

import com.vungle.ads.internal.model.s3;
import defpackage.f94;
import defpackage.fj5;
import defpackage.wq8;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d extends Lambda implements Function0 {
    public final /* synthetic */ j a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar) {
        super(0);
        this.a = jVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("unclosedad: ");
        fj5 fj5Var = this.a.b;
        sbA.append(fj5Var.b(f94.H(fj5Var.b, wq8.d(List.class, KTypeProjection.INSTANCE.invariant(wq8.c(s3.class)))), this.a.b().c()));
        return sbA.toString();
    }
}
