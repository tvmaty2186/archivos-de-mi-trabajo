package defpackage;

import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.ArrayList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class kz2 implements Runnable, ry2 {
    public static final ThreadPoolExecutor f = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 30, TimeUnit.SECONDS, new SynchronousQueue(), new ce3(1, "OkDownload DynamicSerial"));
    public volatile boolean a;
    public volatile boolean b;
    public volatile pz2 c;
    public final ArrayList d;
    public final ny0 e;

    public kz2(hd7 hd7Var) {
        ArrayList arrayList = new ArrayList();
        this.a = false;
        this.b = false;
        ArrayList arrayList2 = new ArrayList();
        if (!arrayList2.contains(this)) {
            arrayList2.add(this);
        }
        if (!arrayList2.contains(hd7Var)) {
            arrayList2.add(hd7Var);
        }
        this.e = new ny0((ry2[]) arrayList2.toArray(new ry2[arrayList2.size()]), 1);
        this.d = arrayList;
    }

    @Override // defpackage.ry2
    public final synchronized void c(pz2 pz2Var, EndCause endCause, Exception exc) {
        if (endCause != EndCause.CANCELED && pz2Var == this.c) {
            this.c = null;
        }
    }

    @Override // defpackage.ry2
    public final void h(pz2 pz2Var) {
        this.c = pz2Var;
    }

    public final synchronized void m() {
        if (this.b) {
            this.d.size();
            return;
        }
        this.b = true;
        if (this.c != null) {
            pz2 pz2Var = this.c;
            pz2Var.getClass();
            fd7.c().a.a(pz2Var);
            this.d.add(0, this.c);
            this.c = null;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        pz2 pz2Var;
        while (true) {
            synchronized (this) {
                if (this.d.isEmpty() || this.b) {
                    break;
                    break;
                }
                pz2Var = (pz2) this.d.remove(0);
            }
            pz2Var.o = this.e;
            ny2 ny2Var = fd7.c().a;
            ny2Var.getClass();
            Objects.toString(pz2Var);
            synchronized (ny2Var) {
                try {
                    if (!ny2Var.f(pz2Var)) {
                        if (!(ny2Var.g(pz2Var, ny2Var.b) || ny2Var.g(pz2Var, ny2Var.c) || ny2Var.g(pz2Var, ny2Var.d))) {
                            iy2 iy2Var = new iy2(pz2Var, false, ny2Var.f3767i);
                            ny2Var.d.add(iy2Var);
                            iy2Var.run();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.c = null;
        this.a = false;
    }

    @Override // defpackage.ry2
    public final void d(pz2 pz2Var, vr0 vr0Var) {
    }

    @Override // defpackage.ry2
    public final void e(pz2 pz2Var, Map map) {
    }

    @Override // defpackage.ry2
    public final void a(pz2 pz2Var, int i2, Map map) {
    }

    @Override // defpackage.ry2
    public final void f(pz2 pz2Var, int i2, long j) {
    }

    @Override // defpackage.ry2
    public final void g(pz2 pz2Var, vr0 vr0Var, ResumeFailedCause resumeFailedCause) {
    }

    @Override // defpackage.ry2
    public final void j(pz2 pz2Var, int i2, long j) {
    }

    @Override // defpackage.ry2
    public final void k(pz2 pz2Var, int i2, long j) {
    }

    @Override // defpackage.ry2
    public final void l(pz2 pz2Var, int i2, Map map) {
    }

    @Override // defpackage.ry2
    public final void i(int i2, int i3, pz2 pz2Var, Map map) {
    }
}
