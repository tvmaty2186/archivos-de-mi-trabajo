package com.bytedance.sdk.component.lt.ycx.ycx.ycx;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class ycx extends zb {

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

    @Override // com.bytedance.sdk.component.lt.ycx.ycx.ycx.zb
    public /* bridge */ /* synthetic */ zb.C0073zb ycx() {
        return super.ycx();
    }
}
