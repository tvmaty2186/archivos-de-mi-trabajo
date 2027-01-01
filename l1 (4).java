package io.adjoe.core.net;

import android.content.Context;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import defpackage.hf7;
import defpackage.if7;
import defpackage.nub;
import defpackage.qub;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.internal.TriggerWorker;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class l1 {
    public static void a(Context context) {
        context.getClass();
        try {
            Lazy lazy = e7.a;
            JoeLogger.Log logTrace = ((JoeLogger) lazy.getValue()).trace("Starting AppTracker");
            LogTag logTag = m1.a;
            logTrace.withTag(logTag);
            logTrace.log();
            cf cfVar = (cf) z3.Z.getValue();
            cfVar.getClass();
            boolean z = false;
            char c = cfVar.a.get("m", 0) == 1 ? (char) 2 : (char) 1;
            boolean z2 = cfVar.a.get("i", false);
            boolean zT = io.adjoe.sdk.internal.o.t(context);
            if (cfVar.a.get("bl", false) && !fe.b.a(context).b().isEmpty()) {
                z = true;
            }
            if (c == 2) {
                return;
            }
            if (z2 && (zT || z)) {
                b(context);
                return;
            }
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Called startAppActivityTracking, but TOS = " + z2 + ", usage tracking allowed = " + zT);
            logWarn.withTag(logTag);
            logWarn.log();
        } catch (Exception e) {
            JoeLogger.Log logWarn2 = ((JoeLogger) e7.a.getValue()).warn("Error in startAppActivityTracking");
            logWarn2.withTag(m1.a);
            logWarn2.withError(e);
            logWarn2.log();
            u4 u4Var = new u4("usage-collection");
            u4Var.e = "Exception in startAppActivityTracking";
            u4Var.f = e;
            u4Var.a();
        }
    }

    public static void b(Context context) {
        Lazy lazy = e7.a;
        JoeLogger.Log logTrace = ((JoeLogger) lazy.getValue()).trace("running trigger worker");
        logTrace.withTag(m1.a);
        logTrace.log();
        LogTag logTag = vg.a;
        if (!bd.a()) {
            JoeLogger.Log logDebug = ((JoeLogger) lazy.getValue()).debug("WorkManager can only be triggered on main process");
            logDebug.withTag(vg.a);
            logDebug.log();
            return;
        }
        try {
            hf7 hf7Var = new hf7(TriggerWorker.class);
            ((Set) hf7Var.d).add("TriggerWorker");
            hf7Var.i(BackoffPolicy.LINEAR, 10000L, TimeUnit.MILLISECONDS);
            hf7Var.j(5L, TimeUnit.SECONDS);
            if7 if7Var = (if7) hf7Var.c();
            context.getClass();
            androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
            aVarB.getClass();
            ExistingWorkPolicy existingWorkPolicy = ExistingWorkPolicy.KEEP;
            existingWorkPolicy.getClass();
            new nub(aVarB, "RUN_TRIGGER", existingWorkPolicy, kotlin.collections.a.b(if7Var)).a();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Unable to startTriggerWorker"), new LogTag[]{vg.a}, e);
        }
    }
}
