package io.adjoe.core.net;

import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class p {
    public final /* synthetic */ r a;

    public p(r rVar) {
        this.a = rVar;
    }

    public final void a(Object obj) {
        fd fdVar = (fd) obj;
        r rVar = this.a;
        try {
            t tVar = rVar.c;
            tVar.a(rVar.a, fdVar, tVar.b, rVar.b);
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Error running results"), new LogTag[]{c1.n}, e);
        }
    }
}
