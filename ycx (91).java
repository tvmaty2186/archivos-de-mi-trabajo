package com.bytedance.sdk.openadsdk.core.ul;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class ycx extends sya {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile ycx ycx;

    private ycx(Context context) {
        super(context);
    }

    public static ycx ycx(Context context) {
        if (ycx == null) {
            synchronized (ycx.class) {
                try {
                    if (ycx == null) {
                        ycx = new ycx(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return ycx;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ul.sya
    public /* bridge */ /* synthetic */ sya.C0122sya ycx() {
        return super.ycx();
    }
}
