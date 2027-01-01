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
import io.adjoe.sdk.internal.IdleDeviceWorker;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class vg {
    public static final LogTag a = f7.q;

    public static final void a(Context context, ExistingWorkPolicy existingWorkPolicy) {
        if (!bd.a()) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("WorkManager can only be triggered on main process");
            logDebug.withTag(a);
            logDebug.log();
            return;
        }
        try {
            hf7 hf7Var = new hf7(IdleDeviceWorker.class);
            hf7Var.j(1L, TimeUnit.MINUTES);
            ((Set) hf7Var.d).add("IdleDeviceWorker");
            hf7Var.i(BackoffPolicy.LINEAR, 30L, TimeUnit.SECONDS);
            if7 if7Var = (if7) hf7Var.c();
            context.getClass();
            androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
            aVarB.getClass();
            existingWorkPolicy.getClass();
            new nub(aVarB, "IdleDeviceWorker", existingWorkPolicy, kotlin.collections.a.b(if7Var)).a();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Unable to startIdleDeviceWorker"), new LogTag[]{a}, e);
        }
    }

    public static final void b(Context context) {
        if (!bd.a()) {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("WorkManager can only be triggered on main process");
            logDebug.withTag(a);
            logDebug.log();
            return;
        }
        try {
            if (ne.d().longValue() < 524288000) {
                context.getClass();
                androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
                aVarB.getClass();
                androidx.work.impl.utils.b.a(aVarB.c, aVarB.b, aVarB.d);
            }
            JoeLogger.Log logTrace = ((JoeLogger) e7.a.getValue()).trace("WorkManager clean-up done");
            logTrace.withTag(a);
            logTrace.log();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Unable to clean up"), new LogTag[]{a}, e);
        }
    }

    public static final void a(Context context) {
        if (context == null) {
            return;
        }
        if (!bd.a()) {
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("WorkManager can only be cancelled on main process");
            logInfo.withTag(f7.y);
            logInfo.log();
            return;
        }
        try {
            androidx.work.impl.a aVarB = androidx.work.impl.a.b(context);
            aVarB.getClass();
            androidx.work.impl.utils.a.c(aVarB, "IdleDeviceWorker");
            androidx.work.impl.utils.a.c(aVarB, "RUN_TRIGGER");
            androidx.work.impl.utils.a.d(aVarB, "IdleDeviceWorker");
            androidx.work.impl.utils.a.d(aVarB, "TriggerWorker");
            androidx.work.impl.utils.a.d(aVarB, "ReadUploadWorker");
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("WorkManager tasks cancelled");
            logInfo2.withTag(f7.y);
            logInfo2.log();
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).error("Unable to cancel WorkManager tasks"), new LogTag[]{f7.y}, e);
        }
    }
}
