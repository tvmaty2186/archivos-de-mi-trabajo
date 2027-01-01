package io.adjoe.core.net;

import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class uf implements Runnable {
    public final /* synthetic */ vf a;

    public uf(vf vfVar) {
        this.a = vfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        vf vfVar = this.a;
        try {
            if (vfVar.a.u.getAndSet(true)) {
                JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Task was already finished.");
                logWarn.withTag(xf.a);
                logWarn.log();
                return;
            }
            Lazy lazy = e7.a;
            JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("Wait time over");
            LogTag logTag = xf.a;
            logDebug.withTag(logTag);
            logDebug.log();
            wf wfVar = vfVar.a;
            if (wfVar.n == pf.CLICK && !wfVar.y) {
                JoeLogger.Log logDebug2 = ((JoeLogger) lazy.getValue()).debug("Starting default Play Store link");
                logDebug2.withTag(logTag);
                logDebug2.log();
                vfVar.a.b("timeout");
            }
            wf wfVar2 = vfVar.a;
            if (wfVar2.y) {
                str = wfVar2.f3068i;
            } else {
                str = "market://details?id=" + wfVar2.j;
            }
            wfVar2.a(str, "timeout");
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{xf.a}, e);
        }
    }
}
