package io.adjoe.sdk.internal;

import android.content.Context;
import androidx.work.ExistingWorkPolicy;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.dv5;
import defpackage.fv5;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.l1;
import io.adjoe.core.net.m1;
import io.adjoe.core.net.vg;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/internal/IdleDeviceWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class IdleDeviceWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IdleDeviceWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final fv5 doWork() {
        Context applicationContext = getApplicationContext();
        applicationContext.getClass();
        if (o.s(applicationContext)) {
            LogTag logTag = m1.a;
            l1.a(applicationContext);
        } else {
            JoeLogger.Log logDebug = ((JoeLogger) e7.a.getValue()).debug("IdleDeviceWorker - Screen is off.");
            logDebug.withTag(f7.q);
            logDebug.log();
            if (getRunAttemptCount() <= 4) {
                return new dv5();
            }
            vg.a(applicationContext, ExistingWorkPolicy.APPEND);
        }
        return fv5.a();
    }
}
