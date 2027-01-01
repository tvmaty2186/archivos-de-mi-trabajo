package com.vungle.ads.internal.network;

import defpackage.fx8;
import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class n {
    public static o a(Object obj, fx8 fx8Var) {
        fx8Var.getClass();
        if (fx8Var.s()) {
            return new o(fx8Var, obj, 0);
        }
        zg0.p("rawResponse must be successful response");
        return null;
    }

    public static o a(fx8 fx8Var) {
        fx8Var.getClass();
        if (!fx8Var.s()) {
            return new o(fx8Var, null, 0);
        }
        zg0.p("rawResponse should not be successful response");
        return null;
    }
}
