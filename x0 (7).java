package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.a54;
import defpackage.al1;
import defpackage.l2c;
import defpackage.u44;
import defpackage.y44;
import defpackage.z44;
import defpackage.zk1;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KFunction;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class x0 implements u44 {
    public final /* synthetic */ i0 a;
    public final /* synthetic */ a54 b;
    public final /* synthetic */ y44 c;
    public final /* synthetic */ z44 d;
    public final /* synthetic */ a54 e;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q f;
    public final /* synthetic */ com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t g;

    public x0(i0 i0Var, a54 a54Var, y44 y44Var, z44 z44Var, a54 a54Var2, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.q qVar, com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar) {
        this.a = i0Var;
        this.b = a54Var;
        this.c = y44Var;
        this.d = z44Var;
        this.e = a54Var2;
        this.f = qVar;
        this.g = tVar;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0038  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:19:0x0050  */
    /* JADX WARN: Code duplicated, block: B:21:0x0061  */
    /* JADX WARN: Code duplicated, block: B:23:0x0065  */
    /* JADX WARN: Code duplicated, block: B:25:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x0091  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ed A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:45:0x00fd  */
    /* JADX WARN: Instruction removed from duplicated block: B:15:0x0038, please report this as an issue */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        boolean z;
        zl6 zl6Var;
        i0 i0Var;
        Function0 function0;
        androidx.compose.runtime.d dVar;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.t tVar;
        boolean zE;
        Object objF;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) obj;
        al1 al1Var = (al1) obj2;
        int iIntValue = ((Number) obj3).intValue();
        if ((iIntValue & 6) == 0) {
            iIntValue |= ((androidx.compose.runtime.d) al1Var).e(sVar) ? 4 : 2;
        }
        if ((iIntValue & 19) == 18) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                z = sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o;
                zl6Var = zl6.a;
                i0Var = this.a;
                if (z) {
                    androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
                    dVar3.O(1864303375);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) sVar).a;
                    function0 = i0Var != null ? i0Var.b : null;
                    androidx.compose.foundation.layout.f fVar = androidx.compose.foundation.layout.m.b;
                    zl6Var.w(fVar);
                    com.facebook.appevents.i.h(gVar, function0, fVar, dVar3, 384);
                    dVar3.p(false);
                } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                    dVar = (androidx.compose.runtime.d) al1Var;
                    dVar.O(1864311092);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar2 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) sVar).a;
                    Function0 function1 = i0Var != null ? i0Var.a : null;
                    androidx.compose.foundation.layout.f fVar3 = androidx.compose.foundation.layout.m.b;
                    zl6Var.w(fVar3);
                    dVar.O(1864322699);
                    tVar = this.g;
                    zE = dVar.e(tVar);
                    objF = dVar.F();
                    if (zE || objF == zk1.a) {
                        objF = new x$a$a(tVar);
                        dVar.V(objF);
                    }
                    dVar.p(false);
                    c0.o(fVar2, function1, fVar3, this.b, this.c, this.d, this.e, this.f, (Function0) ((KFunction) objF), dVar, 384);
                    dVar.p(false);
                } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) {
                    androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var;
                    dVar4.O(1864325634);
                    com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a aVar = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) sVar).a;
                    function0 = i0Var != null ? i0Var.c : null;
                    androidx.compose.foundation.layout.f fVar4 = androidx.compose.foundation.layout.m.b;
                    zl6Var.w(fVar4);
                    com.facebook.appevents.m.j(aVar, function0, this.d, fVar4, dVar4, 3072);
                    dVar4.p(false);
                } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) {
                    androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) al1Var;
                    dVar5.O(1959794654);
                    dVar5.p(false);
                } else {
                    if (sVar == null) {
                        androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) al1Var;
                        dVar6.O(1864302146);
                        dVar6.p(false);
                        l2c.g();
                        return null;
                    }
                    androidx.compose.runtime.d dVar7 = (androidx.compose.runtime.d) al1Var;
                    dVar7.O(1959832970);
                    dVar7.p(false);
                }
            }
        } else {
            z = sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o;
            zl6Var = zl6.a;
            i0Var = this.a;
            if (z) {
                androidx.compose.runtime.d dVar8 = (androidx.compose.runtime.d) al1Var;
                dVar8.O(1864303375);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.companion.g gVar2 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) sVar).a;
                if (i0Var != null) {
                }
                androidx.compose.foundation.layout.f fVar5 = androidx.compose.foundation.layout.m.b;
                zl6Var.w(fVar5);
                com.facebook.appevents.i.h(gVar2, function0, fVar5, dVar8, 384);
                dVar8.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) {
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(1864311092);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.f fVar6 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q) sVar).a;
                Function0 function2 = i0Var != null ? i0Var.a : null;
                androidx.compose.foundation.layout.f fVar7 = androidx.compose.foundation.layout.m.b;
                zl6Var.w(fVar7);
                dVar.O(1864322699);
                tVar = this.g;
                zE = dVar.e(tVar);
                objF = dVar.F();
                if (zE) {
                    objF = new x$a$a(tVar);
                    dVar.V(objF);
                } else {
                    objF = new x$a$a(tVar);
                    dVar.V(objF);
                }
                dVar.p(false);
                c0.o(fVar6, function2, fVar7, this.b, this.c, this.d, this.e, this.f, (Function0) ((KFunction) objF), dVar, 384);
                dVar.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) {
                androidx.compose.runtime.d dVar9 = (androidx.compose.runtime.d) al1Var;
                dVar9.O(1864325634);
                com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.a aVar2 = ((com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) sVar).a;
                if (i0Var != null) {
                }
                androidx.compose.foundation.layout.f fVar8 = androidx.compose.foundation.layout.m.b;
                zl6Var.w(fVar8);
                com.facebook.appevents.m.j(aVar2, function0, this.d, fVar8, dVar9, 3072);
                dVar9.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) {
                androidx.compose.runtime.d dVar10 = (androidx.compose.runtime.d) al1Var;
                dVar10.O(1959794654);
                dVar10.p(false);
            } else {
                if (sVar == null) {
                    androidx.compose.runtime.d dVar11 = (androidx.compose.runtime.d) al1Var;
                    dVar11.O(1864302146);
                    dVar11.p(false);
                    l2c.g();
                    return null;
                }
                androidx.compose.runtime.d dVar12 = (androidx.compose.runtime.d) al1Var;
                dVar12.O(1959832970);
                dVar12.p(false);
            }
        }
        return Unit.a;
    }
}
