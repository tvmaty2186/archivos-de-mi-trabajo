package com.vungle.ads.internal.executor;

import defpackage.ll;
import java.util.concurrent.Callable;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class g {
    public static final h a(Runnable runnable, Runnable runnable2) {
        int i2 = j.b;
        return runnable instanceof com.vungle.ads.internal.task.i ? new e(runnable, runnable2) : new f(runnable, runnable2);
    }

    public static Callable b(Callable callable, i iVar) {
        return new ll(11, callable, iVar);
    }

    public static final Object a(Callable callable, Function0 function0) {
        callable.getClass();
        function0.getClass();
        try {
            return callable.call();
        } catch (OutOfMemoryError unused) {
            function0.invoke();
            return null;
        }
    }
}
