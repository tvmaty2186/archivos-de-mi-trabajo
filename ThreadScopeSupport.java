package com.facebook.jni;

import com.facebook.jni.annotations.DoNotStrip;
import defpackage.iw6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
@DoNotStrip
public class ThreadScopeSupport {
    static {
        iw6.H("fbjni");
    }

    @DoNotStrip
    private static void runStdFunction(long j) {
        runStdFunctionImpl(j);
    }

    private static native void runStdFunctionImpl(long j);
}
