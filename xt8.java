package defpackage;

import android.os.SystemClock;
import com.google.android.datatransport.Priority;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes.dex */
public final class xt8 {
    public final double a;
    public final double b;
    public final long c;
    public final long d;
    public final int e;
    public final ArrayBlockingQueue f;
    public final ThreadPoolExecutor g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final kc1 f4589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final py5 f4590i;
    public int j;
    public long k;

    public xt8(kc1 kc1Var, ng9 ng9Var, py5 py5Var) {
        double d = ng9Var.d;
        double d2 = ng9Var.e;
        long j = ((long) ng9Var.f) * 1000;
        this.a = d;
        this.b = d2;
        this.c = j;
        this.f4589h = kc1Var;
        this.f4590i = py5Var;
        this.d = SystemClock.elapsedRealtime();
        int i2 = (int) d;
        this.e = i2;
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(i2);
        this.f = arrayBlockingQueue;
        this.g = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, arrayBlockingQueue);
        this.j = 0;
        this.k = 0L;
    }

    public final int a() {
        if (this.k == 0) {
            this.k = System.currentTimeMillis();
        }
        int iCurrentTimeMillis = (int) ((System.currentTimeMillis() - this.k) / this.c);
        int size = this.f.size();
        int i2 = this.j;
        int iMin = size == this.e ? Math.min(100, i2 + iCurrentTimeMillis) : Math.max(0, i2 - iCurrentTimeMillis);
        if (this.j != iMin) {
            this.j = iMin;
            this.k = System.currentTimeMillis();
        }
        return iMin;
    }

    public final void b(b70 b70Var, TaskCompletionSource taskCompletionSource) {
        this.f4589h.g(new u80(b70Var.b(), Priority.HIGHEST, null), new eb2(SystemClock.elapsedRealtime() - this.d < 2000, this, taskCompletionSource, b70Var));
    }
}
