package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.ui;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.linear.freeze.a;
import defpackage.al1;
import defpackage.bm6;
import defpackage.pr0;
import defpackage.w44;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class g implements w44 {
    public final /* synthetic */ bm6 a;
    public final /* synthetic */ Function1 b;

    public g(bm6 bm6Var, Function1 function1) {
        this.a = bm6Var;
        this.b = function1;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    @Override // defpackage.w44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Function1 function1 = (Function1) obj2;
        al1 al1Var = (al1) obj3;
        int iIntValue = ((Number) obj4).intValue();
        ((pr0) obj).getClass();
        function1.getClass();
        if ((iIntValue & 48) == 0) {
            iIntValue |= ((androidx.compose.runtime.d) al1Var).e(function1) ? 32 : 16;
        }
        if ((iIntValue & 145) == 144) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                a.p(function1, this.a, this.b, al1Var, (iIntValue >> 3) & 14);
            }
        } else {
            a.p(function1, this.a, this.b, al1Var, (iIntValue >> 3) & 14);
        }
        return Unit.a;
    }
}
