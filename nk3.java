package defpackage;

import android.os.SystemClock;
import com.liulishuo.okdownload.core.exception.InterruptException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class nk3 implements q35 {
    public final InputStream a;
    public final byte[] b;
    public final gq6 c;
    public final int d;
    public final pz2 e;
    public final pz f = fd7.c().b;

    public nk3(int i2, InputStream inputStream, gq6 gq6Var, pz2 pz2Var) {
        this.d = i2;
        this.a = inputStream;
        this.b = new byte[pz2Var.g];
        this.c = gq6Var;
        this.e = pz2Var;
    }

    @Override // defpackage.q35
    public final long b(jy2 jy2Var) throws IOException {
        if (jy2Var.d.c()) {
            throw InterruptException.SIGNAL;
        }
        fd7.c().f.c(jy2Var.b);
        int i2 = this.a.read(this.b);
        if (i2 == -1) {
            return i2;
        }
        gq6 gq6Var = this.c;
        int i3 = this.d;
        byte[] bArr = this.b;
        synchronized (gq6Var) {
            if (!gq6Var.e) {
                gq6Var.f(i3).c.write(bArr, 0, i2);
                long j = i2;
                gq6Var.c.addAndGet(j);
                ((AtomicLong) gq6Var.b.get(i3)).addAndGet(j);
                IOException iOException = gq6Var.s;
                if (iOException != null) {
                    throw iOException;
                }
                if (gq6Var.n == null) {
                    synchronized (gq6Var.q) {
                        try {
                            if (gq6Var.n == null) {
                                gq6Var.n = gq6.y.submit(gq6Var.q);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        }
        long j2 = i2;
        jy2Var.k += j2;
        pz pzVar = this.f;
        pz2 pz2Var = this.e;
        pzVar.getClass();
        long j3 = pz2Var.n;
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (j3 > 0 && jUptimeMillis - pz2Var.p.get() < j3) {
            return j2;
        }
        jy2Var.a();
        return j2;
    }
}
