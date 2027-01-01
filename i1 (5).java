package com.tapjoy.internal;

import com.tapjoy.TJSession;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class i1 {
    public final String a;
    public final Long b;
    public final Long c;
    public final Integer d;
    public final Long e;
    public final Long f;
    public final Integer g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Integer f2480h;

    public i1() {
        this.a = "";
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
        this.g = null;
        this.f2480h = null;
        TJSession tJSession = TJSession.INSTANCE;
        this.a = tJSession.getSessionId();
        this.b = tJSession.getSessionLastLength();
        this.c = tJSession.getSessionLastTime();
        this.d = Integer.valueOf(tJSession.getSessionTotalCount());
        this.e = tJSession.getSessionTotalLength();
        this.f = tJSession.getDuration();
        this.g = Integer.valueOf(tJSession.getSessionWeeklyFrequency());
        this.f2480h = Integer.valueOf(tJSession.getSessionMonthlyFrequency());
    }
}
