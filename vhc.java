package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.util.concurrent.NamedThreadFactory;
import com.google.android.gms.internal.cloudmessaging.zze;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class vhc {
    public static vhc e;
    public final Context a;
    public final ScheduledExecutorService b;
    public zgc c = new zgc(this);
    public int d = 1;

    public vhc(Context context, ScheduledExecutorService scheduledExecutorService) {
        this.b = scheduledExecutorService;
        this.a = context.getApplicationContext();
    }

    public static synchronized vhc a(Context context) {
        try {
            if (e == null) {
                zze.zza();
                e = new vhc(context, Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1, new NamedThreadFactory("MessengerIpcClient"))));
            }
        } catch (Throwable th) {
            throw th;
        }
        return e;
    }

    public final synchronized Task b(rhc rhcVar) {
        try {
            if (Log.isLoggable("MessengerIpcClient", 3)) {
                "Queueing ".concat(rhcVar.toString());
            }
            if (!this.c.d(rhcVar)) {
                zgc zgcVar = new zgc(this);
                this.c = zgcVar;
                zgcVar.d(rhcVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return rhcVar.b.getTask();
    }
}
