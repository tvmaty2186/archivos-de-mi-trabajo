package com.moloco.sdk.internal;

import defpackage.a54;
import defpackage.al1;
import defpackage.cv9;
import defpackage.hw6;
import defpackage.kj;
import defpackage.pr0;
import defpackage.qhc;
import defpackage.xi7;
import defpackage.yk7;
import defpackage.zl6;
import defpackage.zr6;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j0 implements a54 {
    public final /* synthetic */ kj a;
    public final /* synthetic */ xi7 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;

    public j0(kj kjVar, xi7 xi7Var, String str, String str2, long j, long j2) {
        this.a = kjVar;
        this.b = xi7Var;
        this.c = str;
        this.d = str2;
        this.e = j;
        this.f = j2;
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
        zr6 zr6VarB = androidx.compose.runtime.e.b(cv9Var, al1Var, (iIntValue >> 6) & 14);
        androidx.compose.animation.b.b(zBooleanValue, yk7.P(qhc.w(pr0.a(zl6.a, this.a)), this.b), null, null, null, hw6.S(al1Var, -657845797, new i0(function1, zr6VarB, this.c, this.d, this.e, this.f, function0)), al1Var, ((iIntValue >> 3) & 14) | 196608, 28);
        return Unit.a;
    }
}
