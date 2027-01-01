package com.moloco.sdk.internal.unity_bridge.internal;

import android.os.Handler;
import android.os.Looper;
import com.facebook.g0;
import io.ktor.util.collections.ConcurrentMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class e {
    public final ConcurrentMap a = new ConcurrentMap(0);

    public static Handler a() {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != null) {
            return new Handler(looperMyLooper);
        }
        g0.g("Can't create handler inside thread ", Thread.currentThread(), " that has not called Looper.prepare()");
        return null;
    }
}
