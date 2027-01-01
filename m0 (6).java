package com.tapjoy.internal;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m0 {
    public final Long a;
    public final f1 b;

    public m0() {
        f1 f1Var = new f1();
        this.a = null;
        this.b = f1Var;
        this.a = Long.valueOf(SystemClock.elapsedRealtime() / 1000);
    }
}
