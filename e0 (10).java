package com.tapjoy.internal;

import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class e0 extends Thread {
    public final /* synthetic */ HashMap a;
    public final /* synthetic */ g0 b;

    public e0(g0 g0Var, HashMap map) {
        this.b = g0Var;
        this.a = map;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        super.run();
        e2 e2Var = this.b.e;
        String str = this.b.a + this.b.c;
        HashMap map = this.a;
        e2Var.getClass();
        e2.a(str, "", null, "application/x-www-form-urlencoded", e2.a(map));
    }
}
