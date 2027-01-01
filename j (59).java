package com.moloco.sdk.internal.services;

import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.services.analytics.b$a;
import com.moloco.sdk.internal.services.analytics.b$b;
import defpackage.ds5;
import defpackage.e92;
import defpackage.ij6;
import defpackage.ki1;
import defpackage.uq1;
import defpackage.y02;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class j implements e92 {
    public final com.moloco.sdk.internal.services.analytics.a a;
    public final g b;
    public Long c;
    public boolean d;

    public j(com.moloco.sdk.internal.services.analytics.a aVar, g gVar) {
        aVar.getClass();
        gVar.getClass();
        this.a = aVar;
        this.b = gVar;
    }

    @Override // defpackage.e92
    public final void onStart(ds5 ds5Var) {
        ds5Var.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Application onStart", false, 4, null);
        Long l = this.c;
        if (l != null) {
            MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Background event has been recorded, recording foreground", false, 4, null);
            this.b.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = l.longValue();
            com.moloco.sdk.internal.services.analytics.a aVar = this.a;
            com.moloco.sdk.internal.services.events.e eVar = aVar.c.a;
            if (eVar.a && eVar.c.length() > 0) {
                StringBuilder sbR = ij6.r(jCurrentTimeMillis, "Recording applicationForeground with timestamp: ", ", lastBgTimestamp: ");
                sbR.append(jLongValue);
                MolocoLogger.debug$default(molocoLogger, "AnalyticsService", sbR.toString(), false, 4, null);
                uq1 uq1Var = com.moloco.sdk.internal.scheduling.a.a;
                ki1.C(com.moloco.sdk.internal.scheduling.a.a, null, null, new b$b(aVar, jCurrentTimeMillis, jLongValue, null), 3);
            }
            this.c = null;
            this.d = false;
        }
    }

    @Override // defpackage.e92
    public final void onStop(ds5 ds5Var) {
        ds5Var.getClass();
        MolocoLogger molocoLogger = MolocoLogger.INSTANCE;
        MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Application onStop", false, 4, null);
        if (this.d) {
            MolocoLogger.debug$default(molocoLogger, "SingleObserverBackgroundThenForegroundAnalyticsListener", "Tracking of event is true. Recording background", false, 4, null);
            this.b.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.c = Long.valueOf(jCurrentTimeMillis);
            com.moloco.sdk.internal.services.analytics.a aVar = this.a;
            com.moloco.sdk.internal.services.events.e eVar = aVar.c.a;
            if (!eVar.a || eVar.d.length() <= 0) {
                return;
            }
            MolocoLogger.debug$default(molocoLogger, "AnalyticsService", y02.i(jCurrentTimeMillis, "Recording applicationBackground with timestamp: "), false, 4, null);
            ki1.C(com.moloco.sdk.internal.scheduling.a.a, null, null, new b$a(aVar, jCurrentTimeMillis, null), 3);
        }
    }
}
