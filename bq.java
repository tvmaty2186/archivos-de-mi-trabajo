package defpackage;

import android.os.Process;
import android.os.SystemClock;
import com.crazymaple.apm.transport.ApmConfigRefreshResult$Status;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bq implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ gq b;

    public /* synthetic */ bq(gq gqVar, int i2) {
        this.a = i2;
        this.b = gqVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        gq gqVar = this.b;
        switch (i2) {
            case 0:
                if (gqVar.j) {
                    return;
                }
                try {
                    gqVar.j();
                    return;
                } finally {
                    gqVar.o();
                }
            case 1:
                if (gqVar.z.c) {
                    cb cbVar = new cb(13);
                    if (!gqVar.k || gqVar.j) {
                        ApmConfigRefreshResult$Status.NOT_STARTED.getClass();
                        Unit unit = Unit.a;
                        return;
                    } else {
                        if (!gqVar.r.compareAndSet(false, true)) {
                            ApmConfigRefreshResult$Status.IN_FLIGHT.getClass();
                            Unit unit2 = Unit.a;
                            return;
                        }
                        try {
                            gqVar.f2881h.execute(new ae(8, gqVar, cbVar));
                            return;
                        } catch (RejectedExecutionException unused) {
                            gqVar.r.set(false);
                            ApmConfigRefreshResult$Status.NOT_STARTED.getClass();
                            Unit unit3 = Unit.a;
                            return;
                        }
                    }
                }
                return;
            case 2:
                if (gqVar.x || gqVar.j) {
                    return;
                }
                gqVar.x = true;
                gqVar.n();
                return;
            case 3:
                if (gqVar.b.a) {
                    try {
                        xz8.G("config.lifecycle");
                        Process.myPid();
                        SystemClock.elapsedRealtime();
                        boolean z = gqVar.z.c;
                        SystemClock.elapsedRealtime();
                        SystemClock.elapsedRealtime();
                        break;
                    } catch (Throwable unused2) {
                    }
                }
                gqVar.n();
                gqVar.o();
                return;
            default:
                if (gqVar.j) {
                    return;
                }
                try {
                    gqVar.j();
                    return;
                } finally {
                    gqVar.o();
                }
        }
    }
}
