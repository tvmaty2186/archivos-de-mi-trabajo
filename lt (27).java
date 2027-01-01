package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt extends ul {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile lt ycx;

    private lt(Context context) {
        super(context);
    }

    public static lt ycx(Context context) {
        if (ycx == null) {
            synchronized (lt.class) {
                try {
                    if (ycx == null) {
                        ycx = new lt(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ul
    public /* bridge */ /* synthetic */ ul.sya ycx() {
        return super.ycx();
    }
}
