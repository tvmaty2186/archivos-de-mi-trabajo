package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.al1;
import defpackage.hw6;
import defpackage.mk3;
import defpackage.pr0;
import defpackage.y44;
import defpackage.yk7;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class m implements y44 {
    public static final m a = new m();

    /* JADX WARN: Code duplicated, block: B:30:0x0067  */
    @Override // defpackage.y44
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        int i2;
        pr0 pr0Var = (pr0) obj;
        Boolean bool = (Boolean) obj2;
        boolean zBooleanValue = bool.booleanValue();
        Function0 function0 = (Function0) obj3;
        al1 al1Var = (al1) obj4;
        int iIntValue = ((Number) obj5).intValue();
        pr0Var.getClass();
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
            i2 |= ((androidx.compose.runtime.d) al1Var).e(function0) ? 256 : 128;
        }
        if ((i2 & 1171) == 1170) {
            androidx.compose.runtime.d dVar = (androidx.compose.runtime.d) al1Var;
            if (dVar.x()) {
                dVar.J();
            } else {
                androidx.compose.animation.b.d(bool, yk7.Q(pr0.a(zl6.a, mk3.o), 4.0f), null, hw6.S(al1Var, 170935244, new j(function0)), al1Var, ((i2 >> 3) & 14) | 3072, 4);
            }
        } else {
            androidx.compose.animation.b.d(bool, yk7.Q(pr0.a(zl6.a, mk3.o), 4.0f), null, hw6.S(al1Var, 170935244, new j(function0)), al1Var, ((i2 >> 3) & 14) | 3072, 4);
        }
        return Unit.a;
    }
}
