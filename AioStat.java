package com.aliyun.aio_stat;

import android.content.Context;
import com.aliyun.aio.keep.CalledByNative;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
@CalledByNative
public class AioStat {
    public static boolean init(Context context) {
        if (context != null) {
            nSetApplicationContext(context);
        }
        return nInit();
    }

    private static native boolean nInit();

    private static native boolean nRelease();

    public static native void nSetApplicationContext(Context context);

    public static boolean release() {
        return nRelease();
    }
}
