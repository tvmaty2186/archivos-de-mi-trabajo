package com.applovin.impl;

import defpackage.m5c;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class o2 {
    private static boolean a;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.sdk.l lVar) {
        if (a) {
            return;
        }
        lVar.E().a(h2.h1, "no_ads_loaded");
    }

    public static void b(com.applovin.impl.sdk.l lVar) {
        Long l = (Long) lVar.a(v3.E8);
        if (l.longValue() <= 0) {
            return;
        }
        lVar.s0().a(new x6(lVar, true, "submitIntegrationErrorReport", new m5c(4, lVar)), i6.b.OTHER, TimeUnit.SECONDS.toMillis(l.longValue()));
    }

    public static void a() {
        a = true;
    }
}
