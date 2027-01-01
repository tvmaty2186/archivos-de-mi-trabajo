package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import com.cicada.player.utils.webVtt.VttCssStyle;
import defpackage.al1;
import defpackage.hw6;
import defpackage.kj;
import defpackage.pr0;
import defpackage.wi7;
import defpackage.yk7;
import defpackage.z44;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class b0 implements z44 {
    public final /* synthetic */ kj a;
    public final /* synthetic */ wi7 b;

    public b0(kj kjVar, wi7 wi7Var) {
        this.a = kjVar;
        this.b = wi7Var;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x007a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x007c  */
    /* JADX WARN: Code duplicated, block: B:40:0x007f  */
    @Override // defpackage.z44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6) {
        int i2;
        boolean z;
        pr0 pr0Var = (pr0) obj;
        com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s sVar = (com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.s) obj2;
        Function0 function0 = (Function0) obj3;
        Function0 function1 = (Function0) obj4;
        al1 al1Var = (al1) obj5;
        int iIntValue = ((Number) obj6).intValue();
        pr0Var.getClass();
        function0.getClass();
        function1.getClass();
        if ((iIntValue & 6) == 0) {
            i2 = (((androidx.compose.runtime.d) al1Var).e(pr0Var) ? 4 : 2) | iIntValue;
        } else {
            i2 = iIntValue;
        }
        if ((iIntValue & 48) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(sVar) ? 32 : 16;
        }
        if ((iIntValue & 384) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function0) ? 256 : 128;
        }
        if ((iIntValue & 3072) == 0) {
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function1) ? VttCssStyle.STYLE_HAS_SHADOW_WIDTH : 1024;
        }
        if ((i2 & 9363) == 9362) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                if (sVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                androidx.compose.animation.b.b(z, yk7.P(pr0.a(zl6.a, this.a), this.b), null, null, null, hw6.S(al1Var, 989733896, new a0(sVar, function0, function1)), al1Var, 196608, 28);
            }
        } else {
            if (sVar != null) {
                z = true;
            } else {
                z = false;
            }
            androidx.compose.animation.b.b(z, yk7.P(pr0.a(zl6.a, this.a), this.b), null, null, null, hw6.S(al1Var, 989733896, new a0(sVar, function0, function1)), al1Var, 196608, 28);
        }
        return Unit.a;
    }
}
