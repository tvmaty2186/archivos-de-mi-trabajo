package com.moloco.sdk.internal;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose.h1;
import com.moloco.sdk.xenoss.sdkdevkit.android.core.services.a$a$c$a;
import defpackage.al1;
import defpackage.av9;
import defpackage.hw6;
import defpackage.l2c;
import defpackage.nn;
import defpackage.u44;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class i0 implements u44 {
    public final /* synthetic */ Function1 a;
    public final /* synthetic */ av9 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Function0 g;

    public i0(Function1 function1, zr6 zr6Var, String str, String str2, long j, long j2, Function0 function0) {
        this.a = function1;
        this.b = zr6Var;
        this.c = str;
        this.d = str2;
        this.e = j;
        this.f = j2;
        this.g = function0;
    }

    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        al1 al1Var = (al1) obj2;
        ((Number) obj3).intValue();
        ((nn) obj).getClass();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) this.b.getValue();
        if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(-387247913);
            h1.l(null, a$a$c$a.CTA, this.a, hw6.S(dVar, -1938502477, new h0(this.c, this.d, this.e, this.f, this.g, 0)), dVar, 3120, 1);
            dVar.p(false);
        } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            dVar2.O(-386686441);
            h1.l(null, a$a$c$a.CTA, this.a, hw6.S(dVar2, -868048676, new h0(this.c, this.d, this.e, this.f, this.g, 1)), dVar2, 3120, 1);
            dVar2.p(false);
        } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) {
            androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
            dVar3.O(-386143662);
            dVar3.p(false);
        } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) {
            androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var;
            dVar4.O(-386086126);
            dVar4.p(false);
        } else {
            if (sVar != null) {
                androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) al1Var;
                dVar5.O(-843777307);
                dVar5.p(false);
                l2c.g();
                return null;
            }
            androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) al1Var;
            dVar6.O(-386051437);
            dVar6.p(false);
        }
        return Unit.a;
    }
}
