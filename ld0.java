package defpackage;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ld0 implements b22 {
    public final boolean a;
    public final ArrayList b = new ArrayList(1);
    public int c;
    public e22 d;

    public ld0(boolean z) {
        this.a = z;
    }

    public final void b(int i2) {
        e22 e22Var = this.d;
        int i3 = jya.a;
        for (int i4 = 0; i4 < this.c; i4++) {
            m62 m62Var = (m62) this.b.get(i4);
            boolean z = this.a;
            synchronized (m62Var) {
                ImmutableList immutableList = m62.p;
                if (z && (e22Var.f2659h & 8) != 8) {
                    m62Var.f3617i += (long) i2;
                }
            }
        }
    }

    public final void c() {
        e22 e22Var = this.d;
        int i2 = jya.a;
        for (int i3 = 0; i3 < this.c; i3++) {
            m62 m62Var = (m62) this.b.get(i3);
            boolean z = this.a;
            synchronized (m62Var) {
                try {
                    ImmutableList immutableList = m62.p;
                    if (z && (e22Var.f2659h & 8) != 8) {
                        bxb.m(m62Var.g > 0);
                        m62Var.d.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int i4 = (int) (jElapsedRealtime - m62Var.f3616h);
                        m62Var.j += (long) i4;
                        long j = m62Var.k;
                        long j2 = m62Var.f3617i;
                        m62Var.k = j + j2;
                        if (i4 > 0) {
                            m62Var.f.a((int) Math.sqrt(j2), (j2 * 8000.0f) / i4);
                            if (m62Var.j >= 2000 || m62Var.k >= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED) {
                                m62Var.l = (long) m62Var.f.b();
                            }
                            m62Var.b(i4, m62Var.f3617i, m62Var.l);
                            m62Var.f3616h = jElapsedRealtime;
                            m62Var.f3617i = 0L;
                        }
                        m62Var.g--;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.d = null;
    }

    @Override // defpackage.b22
    public final void d(m62 m62Var) {
        m62Var.getClass();
        ArrayList arrayList = this.b;
        if (arrayList.contains(m62Var)) {
            return;
        }
        arrayList.add(m62Var);
        this.c++;
    }

    public final void e() {
        for (int i2 = 0; i2 < this.c; i2++) {
            ((m62) this.b.get(i2)).getClass();
        }
    }

    public final void f(e22 e22Var) {
        this.d = e22Var;
        for (int i2 = 0; i2 < this.c; i2++) {
            m62 m62Var = (m62) this.b.get(i2);
            boolean z = this.a;
            synchronized (m62Var) {
                try {
                    ImmutableList immutableList = m62.p;
                    if (z && (e22Var.f2659h & 8) != 8) {
                        if (m62Var.g == 0) {
                            m62Var.d.getClass();
                            m62Var.f3616h = SystemClock.elapsedRealtime();
                        }
                        m62Var.g++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
