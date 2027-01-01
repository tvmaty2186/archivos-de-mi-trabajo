package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.nn;
import defpackage.u44;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class d1 implements u44 {
    public final /* synthetic */ boolean a;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p b;
    public final /* synthetic */ long c;

    public d1(boolean z, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar, long j) {
        this.a = z;
        this.b = pVar;
        this.c = j;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        ((Number) obj3).intValue();
        ((nn) obj).getClass();
        com.facebook.appevents.i.l(this.a, this.b, null, this.c, (al1) obj2, 0);
        return Unit.a;
    }
}
