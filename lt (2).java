package com.bytedance.ycx.ycx;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class lt {
    private static Context ycx;

    public static void ycx(Context context) {
        if (context == null) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            ycx = applicationContext;
        } else {
            ycx = context;
        }
    }

    public static Context ycx() {
        return ycx;
    }
}
