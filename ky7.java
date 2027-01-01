package defpackage;

import android.os.Looper;
import android.os.SystemClock;
import com.google.android.exoplayer2.a;
import java.util.concurrent.TimeoutException;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class ky7 {
    public final iy7 a;
    public final gy7 b;
    public final g5a c;
    public int d;
    public Object e;
    public final Looper f;
    public boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3535h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3536i;

    public ky7(gy7 gy7Var, iy7 iy7Var, kda kdaVar, int i2, g5a g5aVar, Looper looper) {
        this.b = gy7Var;
        this.a = iy7Var;
        this.f = looper;
        this.c = g5aVar;
    }

    public final synchronized void a(long j) {
        boolean z;
        jna.h(this.g);
        jna.h(this.f.getThread() != Thread.currentThread());
        this.c.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime() + j;
        while (true) {
            z = this.f3536i;
            if (z || j <= 0) {
                break;
            }
            this.c.getClass();
            wait(j);
            this.c.getClass();
            j = jElapsedRealtime - SystemClock.elapsedRealtime();
        }
        if (!z) {
            throw new TimeoutException("Message delivery timed out.");
        }
    }

    public final synchronized void b(boolean z) {
        this.f3535h = z | this.f3535h;
        this.f3536i = true;
        notifyAll();
    }

    public final void c() {
        jna.h(!this.g);
        this.g = true;
        a aVar = (a) this.b;
        synchronized (aVar) {
            if (!aVar.y && aVar.f969i.isAlive()) {
                aVar.f968h.a(14, this).b();
                return;
            }
            hw6.u0();
            b(false);
        }
    }
}
