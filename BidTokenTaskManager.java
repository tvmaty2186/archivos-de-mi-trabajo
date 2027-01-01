package io.bidmachine;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.s5;
import defpackage.uz0;
import defpackage.vb0;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public class BidTokenTaskManager {

    @Nullable
    private static volatile vb0 instance;

    public static void cancel(@NonNull uz0 uz0Var) {
        Future future;
        vb0 vb0Var = get();
        vb0Var.getClass();
        try {
            uz0Var.a.set(true);
            try {
                future = (Future) vb0Var.b.remove(uz0Var);
            } catch (Throwable unused) {
                future = null;
            }
            if (future == null) {
                return;
            }
            future.cancel(false);
        } catch (Throwable unused2) {
        }
    }

    public static void execute(@NonNull Runnable runnable) {
        vb0 vb0Var = get();
        vb0Var.getClass();
        try {
            vb0Var.a.execute(runnable);
        } catch (Throwable unused) {
        }
    }

    @NonNull
    private static vb0 get() {
        vb0 vb0Var;
        vb0 vb0Var2 = instance;
        if (vb0Var2 != null) {
            return vb0Var2;
        }
        synchronized (vb0.class) {
            try {
                vb0Var = instance;
                if (vb0Var == null) {
                    vb0Var = new vb0();
                    instance = vb0Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return vb0Var;
    }

    public static void schedule(@NonNull uz0 uz0Var, long j, @NonNull TimeUnit timeUnit) {
        vb0 vb0Var = get();
        vb0Var.getClass();
        try {
            uz0Var.a.set(false);
            vb0Var.b.put(uz0Var, vb0Var.a.schedule(new s5(5, vb0Var, uz0Var), j, timeUnit));
        } catch (Throwable unused) {
        }
    }
}
