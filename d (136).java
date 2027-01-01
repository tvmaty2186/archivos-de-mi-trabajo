package com.google.common.hash;

import defpackage.k2a;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {
    public static final k2a a;

    static {
        k2a cVar;
        try {
            new LongAdder();
            cVar = new b();
        } catch (Throwable unused) {
            cVar = new c();
        }
        a = cVar;
    }
}
