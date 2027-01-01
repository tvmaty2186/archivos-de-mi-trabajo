package defpackage;

import android.net.TrafficStats;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import com.android.volley.VolleyError;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final class lz6 extends Thread {
    public final BlockingQueue a;
    public final ei0 b;
    public final hv2 c;
    public final wt9 d;
    public volatile boolean e = false;

    public lz6(PriorityBlockingQueue priorityBlockingQueue, ei0 ei0Var, hv2 hv2Var, wt9 wt9Var) {
        this.a = priorityBlockingQueue;
        this.b = ei0Var;
        this.c = hv2Var;
        this.d = wt9Var;
    }

    private void a() throws Throwable {
        boolean z;
        jz0 jz0Var = (jz0) this.a.take();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            jz0Var.a("network-queue-take");
            if (jz0Var.e()) {
                jz0Var.b("network-discard-cancelled");
                jz0Var.f();
                return;
            }
            TrafficStats.setThreadStatsTag(jz0Var.d);
            m07 m07VarF = this.b.f(jz0Var);
            jz0Var.a("network-http-complete");
            if (m07VarF.e) {
                synchronized (jz0Var.e) {
                    z = jz0Var.k;
                }
                if (z) {
                    jz0Var.b("not-modified");
                    jz0Var.f();
                    return;
                }
            }
            h20 h20VarH = jz0Var.h(m07VarF);
            jz0Var.a("network-parse-complete");
            if (jz0Var.f3448i && ((hx0) h20VarH.c) != null) {
                this.c.c(jz0Var.d(), (hx0) h20VarH.c);
                jz0Var.a("network-cache-written");
            }
            synchronized (jz0Var.e) {
                jz0Var.k = true;
            }
            this.d.Q(jz0Var, h20VarH, null);
            jz0Var.g(h20VarH);
        } catch (VolleyError e) {
            e.setNetworkTimeMs(SystemClock.elapsedRealtime() - jElapsedRealtime);
            jz0Var.getClass();
            wt9 wt9Var = this.d;
            wt9Var.getClass();
            jz0Var.a("post-error");
            ((s00) wt9Var.b).execute(new ky0(jz0Var, 4, new h20(e), null));
            jz0Var.f();
        } catch (Exception e2) {
            Log.e("Volley", vib.a("Unhandled exception %s", e2.toString()), e2);
            VolleyError volleyError = new VolleyError(e2);
            volleyError.setNetworkTimeMs(SystemClock.elapsedRealtime() - jElapsedRealtime);
            wt9 wt9Var2 = this.d;
            wt9Var2.getClass();
            jz0Var.a("post-error");
            ((s00) wt9Var2.b).execute(new ky0(jz0Var, 4, new h20(volleyError), null));
            jz0Var.f();
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws Throwable {
        Process.setThreadPriority(10);
        while (true) {
            try {
                a();
            } catch (InterruptedException unused) {
                if (this.e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                vib.b("Ignoring spurious interrupt of NetworkDispatcher thread; use quit() to terminate it", new Object[0]);
            }
        }
    }
}
