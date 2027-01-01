package com.tapjoy.internal;

import android.app.Application;
import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class h {
    public static Context a;
    public static int b;
    public static final i2 c = new i2();

    public static synchronized void a(Context context) {
        if (context instanceof Application) {
            a = context;
        } else {
            a = context.getApplicationContext();
        }
    }
}
