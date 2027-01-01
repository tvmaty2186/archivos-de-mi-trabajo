package io.adjoe.sdk.internal;

import android.content.Context;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import defpackage.dv5;
import defpackage.fv5;
import io.adjoe.core.net.hd;
import io.adjoe.core.net.l1;
import io.adjoe.core.net.m1;
import io.adjoe.core.net.v;
import io.adjoe.core.net.y5;
import io.adjoe.logger.LogTag;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/adjoe/sdk/internal/ReadUploadWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "context", "Landroidx/work/WorkerParameters;", "workerParams", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "playtime_productionRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class ReadUploadWorker extends Worker {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReadUploadWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    @Override // androidx.work.Worker
    public final fv5 doWork() {
        try {
            Context applicationContext = getApplicationContext();
            applicationContext.getClass();
            ConcurrentLinkedQueue concurrentLinkedQueue = v.b;
            concurrentLinkedQueue.add(applicationContext);
            if (concurrentLinkedQueue.size() <= 1) {
                v.b(applicationContext);
            }
            hd.a(applicationContext);
            new y5().c(getApplicationContext());
            LogTag logTag = m1.a;
            l1.a(applicationContext);
            return fv5.a();
        } catch (Exception unused) {
            return new dv5();
        }
    }
}
