package com.crazymaple.apm.runtime.internal;

import defpackage.is;
import defpackage.px8;
import defpackage.qr;
import defpackage.wb7;
import defpackage.y02;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements wb7 {
    public final wb7 a;
    public final Function0 b;
    public final Function0 c;
    public final Function0 d;

    public b(wb7 wb7Var, String str, qr qrVar, is isVar, is isVar2) {
        wb7Var.getClass();
        str.getClass();
        this.a = wb7Var;
        this.b = qrVar;
        this.c = isVar;
        this.d = isVar2;
    }

    public static String b(Function0 function0) {
        Object objH;
        try {
            px8 px8Var = Result.Companion;
            objH = Result.m806constructorimpl(function0.invoke());
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        if (Result.m812isFailureimpl(objH)) {
            objH = "";
        }
        return (String) objH;
    }

    @Override // defpackage.wb7
    public final String a() {
        String strB = b(this.c);
        if (StringsKt.V(strB)) {
            strB = b(new ObservabilityContextAdapters$currentScreen$1$1(this.a));
        }
        return StringsKt.V(strB) ? b(this.b) : strB;
    }
}
