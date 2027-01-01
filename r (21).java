package io.adjoe.core.net;

import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r {
    public final /* synthetic */ int a;
    public final /* synthetic */ s b;
    public final /* synthetic */ t c;

    public r(t tVar, int i2, s sVar) {
        this.c = tVar;
        this.a = i2;
        this.b = sVar;
    }

    public static void a(Exception exc) {
        qub.r(((JoeLogger) e7.a.getValue()).warn("Error running results"), new LogTag[]{c1.n}, exc);
    }
}
