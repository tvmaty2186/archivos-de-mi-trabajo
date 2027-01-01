package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.hw6;
import defpackage.kj;
import defpackage.pr0;
import defpackage.wi7;
import defpackage.y44;
import defpackage.yk7;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e1 implements y44 {
    public final /* synthetic */ kj a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ long c;

    public e1(kj kjVar, wi7 wi7Var, long j) {
        this.a = kjVar;
        this.b = wi7Var;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0066  */
    /* JADX WARN: Code duplicated, block: B:38:0x007b  */
    @Override // defpackage.y44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i2;
        boolean z;
        pr0 pr0Var = (pr0) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj3;
        al1 al1Var = (al1) obj4;
        int iIntValue = ((Number) obj5).intValue();
        pr0Var.getClass();
        pVar.getClass();
        if ((iIntValue & 6) == 0) {
            i2 = (((androidx.compose.runtime.d) al1Var).e(pr0Var) ? 4 : 2) | iIntValue;
        } else {
            i2 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).f(zBooleanValue) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(pVar) ? 256 : 128;
        }
        if ((i2 & 1171) == 1170) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                if (!zBooleanValue || ((pVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) && ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.n) pVar).a > 0)) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = z;
                androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.a;
                fVar.getClass();
                androidx.compose.animation.b.b(z2, yk7.P(pr0.a(fVar, this.a), this.b), null, null, null, hw6.S(al1Var, -1435522410, new d1(zBooleanValue, pVar, this.c)), al1Var, 196608, 28);
            }
        } else {
            if (zBooleanValue) {
                z = true;
            } else {
                z = true;
            }
            boolean z3 = z;
            androidx.compose.foundation.layout.f fVar2 = androidx.compose.foundation.layout.m.a;
            fVar2.getClass();
            androidx.compose.animation.b.b(z3, yk7.P(pr0.a(fVar2, this.a), this.b), null, null, null, hw6.S(al1Var, -1435522410, new d1(zBooleanValue, pVar, this.c)), al1Var, 196608, 28);
        }
        return Unit.a;
    }
}
