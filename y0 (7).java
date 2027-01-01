package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.bm6;
import defpackage.cba;
import defpackage.ck6;
import defpackage.ju1;
import defpackage.m19;
import defpackage.ona;
import defpackage.pv3;
import defpackage.u44;
import defpackage.zk1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class y0 implements u44 {
    public final /* synthetic */ int a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public y0(String str, Integer num, long j) {
        this.a = 2;
        this.b = str;
        this.d = num;
        this.c = j;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0038  */
    /* JADX WARN: Code duplicated, block: B:12:0x003c  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:37:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:54:0x0136  */
    /* JADX WARN: Code duplicated, block: B:57:0x014f  */
    @Override // defpackage.u44
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        androidx.compose.runtime.d dVar;
        boolean zE;
        Object objF;
        androidx.compose.runtime.d dVar2;
        boolean zE2;
        Object objF2;
        cba cbaVar;
        androidx.compose.runtime.d dVar3;
        long j;
        int i2 = this.a;
        ck6 ck6Var = zk1.a;
        Object obj4 = this.d;
        switch (i2) {
            case 0:
                bm6 bm6Var = (bm6) obj;
                al1 al1Var = (al1) obj2;
                int iIntValue = ((Number) obj3).intValue();
                Function0 function0 = (Function0) obj4;
                bm6Var.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= ((androidx.compose.runtime.d) al1Var).e(bm6Var) ? 4 : 2;
                }
                if ((iIntValue & 19) == 18) {
                    androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var;
                    if (dVar4.x()) {
                        dVar4.J();
                    } else {
                        dVar = (androidx.compose.runtime.d) al1Var;
                        dVar.O(-1483951655);
                        zE = dVar.e(function0) | dVar.e(null);
                        objF = dVar.F();
                        if (zE || objF == ck6Var) {
                            objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(1, function0);
                            dVar.V(objF);
                        }
                        dVar.p(false);
                        c0.i(bm6Var, this.b, this.c, (Function0) objF, dVar, iIntValue & 14);
                    }
                } else {
                    dVar = (androidx.compose.runtime.d) al1Var;
                    dVar.O(-1483951655);
                    zE = dVar.e(function0) | dVar.e(null);
                    objF = dVar.F();
                    if (zE) {
                        objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(1, function0);
                        dVar.V(objF);
                    } else {
                        objF = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(1, function0);
                        dVar.V(objF);
                    }
                    dVar.p(false);
                    c0.i(bm6Var, this.b, this.c, (Function0) objF, dVar, iIntValue & 14);
                }
                break;
            case 1:
                bm6 bm6Var2 = (bm6) obj;
                al1 al1Var2 = (al1) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                Function0 function1 = (Function0) obj4;
                bm6Var2.getClass();
                if ((iIntValue2 & 6) == 0) {
                    iIntValue2 |= ((androidx.compose.runtime.d) al1Var2).e(bm6Var2) ? 4 : 2;
                }
                if ((iIntValue2 & 19) == 18) {
                    androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) al1Var2;
                    if (dVar5.x()) {
                        dVar5.J();
                    } else {
                        dVar2 = (androidx.compose.runtime.d) al1Var2;
                        dVar2.O(-1483932583);
                        zE2 = dVar2.e(function1) | dVar2.e(null);
                        objF2 = dVar2.F();
                        if (zE2 || objF2 == ck6Var) {
                            objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(2, function1);
                            dVar2.V(objF2);
                        }
                        dVar2.p(false);
                        c0.i(bm6Var2, this.b, this.c, (Function0) objF2, dVar2, iIntValue2 & 14);
                    }
                } else {
                    dVar2 = (androidx.compose.runtime.d) al1Var2;
                    dVar2.O(-1483932583);
                    zE2 = dVar2.e(function1) | dVar2.e(null);
                    objF2 = dVar2.F();
                    if (zE2) {
                        objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(2, function1);
                        dVar2.V(objF2);
                    } else {
                        objF2 = new com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui.h(2, function1);
                        dVar2.V(objF2);
                    }
                    dVar2.p(false);
                    c0.i(bm6Var2, this.b, this.c, (Function0) objF2, dVar2, iIntValue2 & 14);
                }
                break;
            default:
                al1 al1Var3 = (al1) obj2;
                int iIntValue3 = ((Number) obj3).intValue();
                ((m19) obj).getClass();
                if ((iIntValue3 & 17) == 16) {
                    androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) al1Var3;
                    if (dVar6.x()) {
                        dVar6.J();
                    } else {
                        Integer num = (Integer) obj4;
                        cbaVar = num != null ? new cba(ju1.A(num.intValue())) : null;
                        dVar3 = (androidx.compose.runtime.d) al1Var3;
                        dVar3.O(-1245056940);
                        if (cbaVar == null) {
                            j = ((ona) dVar3.j(androidx.compose.material.k.a)).k.a.b;
                        } else {
                            j = cbaVar.a;
                        }
                        long j2 = j;
                        dVar3.p(false);
                        androidx.compose.material.i.b(this.b, null, this.c, j2, null, pv3.f, null, 0L, null, null, 0L, 2, false, 1, null, null, dVar3, 196608, 3120, 55250);
                    }
                } else {
                    Integer num2 = (Integer) obj4;
                    if (num2 != null) {
                    }
                    dVar3 = (androidx.compose.runtime.d) al1Var3;
                    dVar3.O(-1245056940);
                    if (cbaVar == null) {
                        j = ((ona) dVar3.j(androidx.compose.material.k.a)).k.a.b;
                    } else {
                        j = cbaVar.a;
                    }
                    long j3 = j;
                    dVar3.p(false);
                    androidx.compose.material.i.b(this.b, null, this.c, j3, null, pv3.f, null, 0L, null, null, 0L, 2, false, 1, null, null, dVar3, 196608, 3120, 55250);
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ y0(String str, long j, Function0 function0, int i2) {
        this.a = i2;
        this.b = str;
        this.c = j;
        this.d = function0;
    }
}
