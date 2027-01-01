package io.adjoe.sdk.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.BackoffPolicy;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.fv5;
import defpackage.hf7;
import defpackage.if7;
import defpackage.qub;
import io.adjoe.core.net.bd;
import io.adjoe.core.net.cf;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.fe;
import io.adjoe.core.net.vg;
import io.adjoe.core.net.z3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import java.util.Set;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class TriggerWorker extends Worker {
    public TriggerWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    @Override // androidx.work.Worker
    public final fv5 doWork() {
        Context applicationContext = getApplicationContext();
        boolean zS = o.s(applicationContext);
        cf cfVar = (cf) z3.Z.getValue();
        Boolean bool = Boolean.FALSE;
        boolean zBooleanValue = ((Boolean) cfVar.a("i", Boolean.class, bool)).booleanValue();
        boolean zT = o.t(applicationContext);
        boolean z = ((Boolean) cfVar.a("bl", Boolean.class, bool)).booleanValue() && !fe.b.a(applicationContext).b().isEmpty();
        if (zS && zBooleanValue && (zT || z)) {
            LogTag logTag = vg.a;
            if (bd.a()) {
                try {
                    hf7 hf7Var = new hf7(ReadUploadWorker.class);
                    hf7Var.j(20L, TimeUnit.SECONDS);
                    hf7Var.i(BackoffPolicy.LINEAR, 10000L, TimeUnit.MILLISECONDS);
                    ((Set) hf7Var.d).add("ReadUploadWorker");
                    if7 if7Var = (if7) hf7Var.c();
                    applicationContext.getClass();
                    androidx.work.impl.a aVarB = androidx.work.impl.a.b(applicationContext);
                    aVarB.getClass();
                    aVarB.a(if7Var);
                } catch (Exception e) {
                    qub.r(((JoeLogger) e7.a.getValue()).error("Unable to startRewardUsageWorker"), new LogTag[]{vg.a}, e);
                }
            } else {
                JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("WorkManager can only be triggered on main process");
                logDebug.withTag(vg.a);
                logDebug.log();
            }
        }
        if (!zS && zBooleanValue && (zT || z)) {
            LogTag logTag2 = vg.a;
            vg.a(applicationContext, ExistingWorkPolicy.KEEP);
        }
        return fv5.a();
    }
}
