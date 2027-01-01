package com.bykv.vk.openvk.ycx.ycx.zb.zb;

import android.os.Looper;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final class ycx {
    public static boolean ycx() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }
}
