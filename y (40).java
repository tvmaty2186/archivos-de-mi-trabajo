package com.vungle.ads.internal.util;

import android.os.Handler;
import android.os.Looper;
import defpackage.t1c;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class y {
    public static final Handler a = new Handler(Looper.getMainLooper());

    public static void a(Function0 function0) {
        function0.getClass();
        if (a()) {
            function0.invoke();
        } else {
            a.post(new t1c(5, function0));
        }
    }

    public static final void b(Function0 function0) {
        function0.getClass();
        function0.invoke();
    }

    public static boolean a() {
        Looper mainLooper = Looper.getMainLooper();
        if (mainLooper == null) {
            return false;
        }
        return mainLooper.isCurrentThread();
    }
}
