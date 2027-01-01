package defpackage;

import android.content.Context;
import com.google.android.gms.common.internal.MethodInvocation;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLogging;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.tasks.Task;
import j$.time.Duration;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class mdc {
    public static mdc d;
    public static final Duration e = Duration.ofMinutes(30);
    public final oec a;
    public final TelemetryLoggingClient b;
    public final AtomicLong c = new AtomicLong(-1);

    public mdc(Context context, oec oecVar) {
        this.b = TelemetryLogging.getClient(context, TelemetryLoggingOptions.builder().setApi("measurement:api").build());
        this.a = oecVar;
    }

    public static mdc a(oec oecVar) {
        if (d == null) {
            d = new mdc(oecVar.a, oecVar);
        }
        return d;
    }

    public final synchronized void b(int i2, int i3, long j, long j2) {
        long jElapsedRealtime = this.a.n.elapsedRealtime();
        if (this.c.get() != -1 && jElapsedRealtime - this.c.get() <= e.toMillis()) {
            return;
        }
        Task<Void> taskLog = this.b.log(new TelemetryData(0, Arrays.asList(new MethodInvocation(36301, i2, 0, j, j2, null, null, 0, i3))));
        e61 e61Var = new e61(9);
        e61Var.c = this;
        e61Var.b = jElapsedRealtime;
        taskLog.addOnFailureListener(e61Var);
    }
}
