package defpackage;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class md0 implements c22 {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public f22 d;

    public md0(boolean z) {
        this.a = z;
    }

    public final void c(int i2) {
        boolean z;
        f22 f22Var = this.d;
        int i3 = iya.a;
        for (int i4 = 0; i4 < this.c; i4++) {
            n62 n62Var = (n62) this.b.get(i4);
            boolean z2 = this.a;
            synchronized (n62Var) {
                ImmutableList immutableList = n62.n;
                if (z2) {
                    int i5 = f22Var.f2729h;
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    n62Var.f3704h += (long) i2;
                }
            }
        }
    }

    public final void d() {
        boolean z;
        f22 f22Var = this.d;
        int i2 = iya.a;
        for (int i3 = 0; i3 < this.c; i3++) {
            n62 n62Var = (n62) this.b.get(i3);
            boolean z2 = this.a;
            synchronized (n62Var) {
                try {
                    ImmutableList immutableList = n62.n;
                    if (z2) {
                        int i4 = f22Var.f2729h;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        jna.h(n62Var.f > 0);
                        n62Var.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i5 = (int) (jElapsedRealtime - n62Var.g);
                        n62Var.j += (long) i5;
                        long j = n62Var.k;
                        long j2 = n62Var.f3704h;
                        n62Var.k = j + j2;
                        if (i5 > 0) {
                            n62Var.c.a((int) Math.sqrt(j2), (j2 * 8000.0f) / i5);
                            if (n62Var.j >= 2000 || n62Var.k >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                                n62Var.l = (long) n62Var.c.b();
                            }
                            n62Var.b(i5, n62Var.f3704h, n62Var.l);
                            n62Var.g = jElapsedRealtime;
                            n62Var.f3704h = 0L;
                        }
                        n62Var.f--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.d = null;
    }

    public final void e() {
        for (int i2 = 0; i2 < this.c; i2++) {
            ((n62) this.b.get(i2)).getClass();
        }
    }

    public final void f(f22 f22Var) {
        boolean z;
        this.d = f22Var;
        for (int i2 = 0; i2 < this.c; i2++) {
            n62 n62Var = (n62) this.b.get(i2);
            boolean z2 = this.a;
            synchronized (n62Var) {
                try {
                    ImmutableList immutableList = n62.n;
                    if (z2) {
                        int i3 = f22Var.f2729h;
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        if (n62Var.f == 0) {
                            n62Var.d.getClass();
                            n62Var.g = SystemClock.elapsedRealtime();
                        }
                        n62Var.f++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Override // defpackage.c22
    public final void i(n62 n62Var) {
        n62Var.getClass();
        ArrayList arrayList = this.b;
        if (arrayList.contains(n62Var)) {
            return;
        }
        arrayList.add(n62Var);
        this.c++;
    }
}
