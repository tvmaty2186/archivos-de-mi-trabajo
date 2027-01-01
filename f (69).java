package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import defpackage.al1;
import defpackage.bm6;
import defpackage.cv9;
import defpackage.l2c;
import defpackage.pr0;
import defpackage.y44;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class f implements y44 {
    public final /* synthetic */ bm6 a;
    public final /* synthetic */ Function1 b;

    public f(bm6 bm6Var, Function1 function1) {
        this.a = bm6Var;
        this.b = function1;
    }

    @Override // defpackage.y44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        Function1 function1 = (Function1) obj2;
        cv9 cv9Var = (cv9) obj3;
        al1 al1Var = (al1) obj4;
        int iIntValue = ((Number) obj5).intValue();
        ((pr0) obj).getClass();
        function1.getClass();
        if (cv9Var != null) {
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.s) androidx.compose.runtime.e.b(cv9Var, al1Var, 0).getValue();
            boolean z = sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.q;
            bm6 bm6Var = this.a;
            Function1 function2 = this.b;
            if (z) {
                androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(-784864057);
                a.p(function1, bm6Var, function2, dVar, (iIntValue >> 3) & 14);
                dVar.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.o) {
                androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
                dVar2.O(-784619033);
                a.p(function1, bm6Var, function2, dVar2, (iIntValue >> 3) & 14);
                dVar2.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.p) {
                androidx.compose.runtime.d dVar3 = (androidx.compose.runtime.d) al1Var;
                dVar3.O(-784385696);
                dVar3.p(false);
            } else if (sVar instanceof com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.ad.r) {
                androidx.compose.runtime.d dVar4 = (androidx.compose.runtime.d) al1Var;
                dVar4.O(-784328160);
                dVar4.p(false);
            } else {
                if (sVar != null) {
                    androidx.compose.runtime.d dVar5 = (androidx.compose.runtime.d) al1Var;
                    dVar5.O(-1687887852);
                    dVar5.p(false);
                    l2c.g();
                    return null;
                }
                androidx.compose.runtime.d dVar6 = (androidx.compose.runtime.d) al1Var;
                dVar6.O(-784293440);
                dVar6.p(false);
            }
        }
        return Unit.a;
    }
}
