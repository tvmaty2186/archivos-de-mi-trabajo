package defpackage;

import android.content.Context;
import android.net.Network;
import android.net.Uri;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.work.WorkerParameters;
import androidx.work.a;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class gv5 {

    @NonNull
    private Context mAppContext;
    private final AtomicInteger mStopReason = new AtomicInteger(-256);
    private boolean mUsed;

    @NonNull
    private WorkerParameters mWorkerParams;

    public gv5(Context context, WorkerParameters workerParameters) {
        if (context == null) {
            zg0.p("Application Context is null");
            throw null;
        }
        if (workerParameters == null) {
            zg0.p("WorkerParameters is null");
            throw null;
        }
        this.mAppContext = context;
        this.mWorkerParams = workerParameters;
    }

    @NonNull
    public final Context getApplicationContext() {
        return this.mAppContext;
    }

    @NonNull
    public Executor getBackgroundExecutor() {
        return this.mWorkerParams.f;
    }

    public abstract zu5 getForegroundInfoAsync();

    @NonNull
    public final UUID getId() {
        return this.mWorkerParams.a;
    }

    @NonNull
    public final a getInputData() {
        return this.mWorkerParams.b;
    }

    @Nullable
    public final Network getNetwork() {
        return (Network) this.mWorkerParams.d.d;
    }

    public final int getRunAttemptCount() {
        return this.mWorkerParams.e;
    }

    public final int getStopReason() {
        return this.mStopReason.get();
    }

    @NonNull
    public final Set<String> getTags() {
        return this.mWorkerParams.c;
    }

    @NonNull
    public e8a getTaskExecutor() {
        return this.mWorkerParams.f279h;
    }

    @NonNull
    public final List<String> getTriggeredContentAuthorities() {
        return (List) this.mWorkerParams.d.b;
    }

    @NonNull
    public final List<Uri> getTriggeredContentUris() {
        return (List) this.mWorkerParams.d.c;
    }

    @NonNull
    public qvb getWorkerFactory() {
        return this.mWorkerParams.f280i;
    }

    public final boolean isStopped() {
        return this.mStopReason.get() != -256;
    }

    public final boolean isUsed() {
        return this.mUsed;
    }

    @NonNull
    public final zu5 setForegroundAsync(@NonNull zw3 zw3Var) {
        sub subVar = this.mWorkerParams.k;
        Context applicationContext = getApplicationContext();
        UUID id = getId();
        zb9 zb9Var = subVar.a.a;
        pe peVar = new pe(subVar, id, zw3Var, applicationContext, 19);
        zb9Var.getClass();
        return l8c.l(new cd(zb9Var, "setForegroundAsync", 10, peVar));
    }

    @NonNull
    public zu5 setProgressAsync(@NonNull a aVar) {
        avb avbVar = this.mWorkerParams.j;
        getApplicationContext();
        UUID id = getId();
        zb9 zb9Var = avbVar.b.a;
        ft6 ft6Var = new ft6(avbVar, 28, id, aVar);
        zb9Var.getClass();
        return l8c.l(new cd(zb9Var, "updateProgress", 10, ft6Var));
    }

    public final void setUsed() {
        this.mUsed = true;
    }

    public abstract zu5 startWork();

    public final void stop(int i2) {
        if (this.mStopReason.compareAndSet(-256, i2)) {
            onStopped();
        }
    }

    public void onStopped() {
    }
}
