package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.a54;
import defpackage.al1;
import defpackage.bd;
import defpackage.pr0;
import defpackage.y44;
import defpackage.zk1;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements a54 {
    public final /* synthetic */ y44 a;

    public j0(y44 y44Var) {
        this.a = y44Var;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:48:0x00bd  */
    @Override // defpackage.a54
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        int i2;
        androidx.compose.runtime.d dVar;
        boolean zE;
        Object objF;
        pr0 pr0Var = (pr0) obj;
        Boolean bool = (Boolean) obj2;
        boolean zBooleanValue = bool.booleanValue();
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p pVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.p) obj3;
        Function1 function1 = (Function1) obj4;
        Function0 function0 = (Function0) obj5;
        al1 al1Var = (al1) obj6;
        int iIntValue = ((Number) obj7).intValue();
        pr0Var.getClass();
        pVar.getClass();
        function1.getClass();
        function0.getClass();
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
        if ((iIntValue & 3072) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function1) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((iIntValue & 24576) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function0) ? 16384 : 8192;
        }
        if ((74899 & i2) == 74898) {
            androidx.compose.runtime.d dVar2 = (androidx.compose.runtime.d) al1Var;
            if (dVar2.x()) {
                dVar2.J();
            } else {
                dVar = (androidx.compose.runtime.d) al1Var;
                dVar.O(263793858);
                zE = dVar.e(pVar) | dVar.e(function0) | dVar.e(function1) | dVar.f(zBooleanValue);
                objF = dVar.F();
                if (zE || objF == zk1.a) {
                    objF = new bd(pVar, function0, function1, zBooleanValue);
                    dVar.V(objF);
                }
                dVar.p(false);
                this.a.invoke(pr0Var, bool, (Function0) objF, dVar, Integer.valueOf(i2 & 126));
            }
        } else {
            dVar = (androidx.compose.runtime.d) al1Var;
            dVar.O(263793858);
            zE = dVar.e(pVar) | dVar.e(function0) | dVar.e(function1) | dVar.f(zBooleanValue);
            objF = dVar.F();
            if (zE) {
                objF = new bd(pVar, function0, function1, zBooleanValue);
                dVar.V(objF);
            } else {
                objF = new bd(pVar, function0, function1, zBooleanValue);
                dVar.V(objF);
            }
            dVar.p(false);
            this.a.invoke(pr0Var, bool, (Function0) objF, dVar, Integer.valueOf(i2 & 126));
        }
        return Unit.a;
    }
}
