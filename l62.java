package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class l62 {
    public final /* synthetic */ n62 a;

    public /* synthetic */ l62(n62 n62Var) {
        this.a = n62Var;
    }

    public final void a(int i2) {
        n62 n62Var = this.a;
        synchronized (n62Var) {
            int i3 = n62Var.f3705i;
            if (i3 == 0 || n62Var.e) {
                if (i3 == i2) {
                    return;
                }
                n62Var.f3705i = i2;
                if (i2 != 1 && i2 != 0 && i2 != 8) {
                    n62Var.l = n62Var.a(i2);
                    n62Var.d.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    n62Var.b(n62Var.f > 0 ? (int) (jElapsedRealtime - n62Var.g) : 0, n62Var.f3704h, n62Var.l);
                    n62Var.g = jElapsedRealtime;
                    n62Var.f3704h = 0L;
                    n62Var.k = 0L;
                    n62Var.j = 0L;
                    kn9 kn9Var = n62Var.c;
                    kn9Var.b.clear();
                    kn9Var.d = -1;
                    kn9Var.e = 0;
                    kn9Var.f = 0;
                }
            }
        }
    }
}
