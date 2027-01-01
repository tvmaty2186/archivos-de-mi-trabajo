package io.adjoe.core.net;

import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.ArrayList;
import java.util.Timer;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class qf implements Runnable {
    public final /* synthetic */ wf a;

    public qf(wf wfVar) {
        this.a = wfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.x = new ArrayList();
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("Start loading");
            logDebug.withData("trackingLink", this.a.f3068i);
            logDebug.withData("type", this.a.n);
            logDebug.withTag(xf.a);
            logDebug.log();
            this.a.a();
            Timer timer = xf.d;
            wf wfVar = this.a;
            timer.schedule(wfVar.e, wfVar.a);
            wf wfVar2 = this.a;
            LogTag logTag = io.adjoe.sdk.internal.o.a;
            wfVar2.v = System.currentTimeMillis();
            this.a.c();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
        }
    }
}
