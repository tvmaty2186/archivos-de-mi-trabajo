package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.compose;

import defpackage.a54;
import defpackage.al1;
import defpackage.cv9;
import defpackage.hw6;
import defpackage.mk3;
import defpackage.pr0;
import defpackage.qhc;
import defpackage.xi7;
import defpackage.yk7;
import defpackage.zl6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a1 implements a54 {
    public final /* synthetic */ xi7 a;
    public final /* synthetic */ String b;
    public final /* synthetic */ long c;

    public a1(xi7 xi7Var, String str, long j) {
        this.a = xi7Var;
        this.b = str;
        this.c = j;
    }

    @Override // defpackage.a54
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7) {
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        cv9 cv9Var = (cv9) obj3;
        Function1 function1 = (Function1) obj4;
        Function0 function0 = (Function0) obj5;
        al1 al1Var = (al1) obj6;
        int iIntValue = ((Number) obj7).intValue();
        ((pr0) obj).getClass();
        cv9Var.getClass();
        function1.getClass();
        function0.getClass();
        androidx.compose.animation.b.b(zBooleanValue, yk7.P(qhc.w(pr0.a(zl6.a, mk3.p)), this.a), null, null, null, hw6.S(al1Var, 1004334236, new z0(function1, androidx.compose.runtime.e.b(cv9Var, al1Var, (iIntValue >> 6) & 14), this.b, this.c, function0)), al1Var, ((iIntValue >> 3) & 14) | 196608, 28);
        return Unit.a;
    }
}
