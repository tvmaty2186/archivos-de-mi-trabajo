package com.newleaf.app.android.victor.cmsrn.bridge.loading;

import defpackage.px8;
import defpackage.y02;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class a {
    public final Function0 a;
    public final Function1 b;
    public final Function1 c;
    public final Function1 d;
    public final Function1 e;
    public Object f;

    public a(Function0 function0, Function1 function1, Function1 function2, Function1 function3) {
        NativeLoadingDialogController$1 nativeLoadingDialogController$1 = NativeLoadingDialogController$1.INSTANCE;
        function1.getClass();
        function2.getClass();
        function3.getClass();
        nativeLoadingDialogController$1.getClass();
        this.a = function0;
        this.b = function1;
        this.c = function2;
        this.d = function3;
        this.e = nativeLoadingDialogController$1;
    }

    public final void a() {
        Object objH;
        Object obj = this.f;
        if (obj == null) {
            return;
        }
        this.f = null;
        try {
            px8 px8Var = Result.Companion;
            if (((Boolean) this.b.invoke(obj)).booleanValue()) {
                this.d.invoke(obj);
            }
            objH = Result.m806constructorimpl(Unit.a);
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            this.e.invoke(thM809exceptionOrNullimpl);
        }
    }
}
