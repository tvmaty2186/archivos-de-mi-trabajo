package defpackage;

import android.os.SystemClock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final class os5 extends tv {
    @Override // defpackage.tv
    public final boolean d(jm9 jm9Var) {
        d12 d12Var = jm9Var.a;
        if ((d12Var instanceof tn2 ? ((tn2) d12Var).q : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        d12 d12Var2 = jm9Var.b;
        return (d12Var2 instanceof tn2 ? ((tn2) d12Var2).q : Integer.MAX_VALUE) > 100;
    }

    @Override // defpackage.tv
    public final boolean e() {
        boolean z;
        synchronized (il3.a) {
            try {
                int i2 = il3.c;
                il3.c = i2 + 1;
                if (i2 >= 30 || SystemClock.uptimeMillis() > il3.d + 30000) {
                    il3.c = 0;
                    il3.d = SystemClock.uptimeMillis();
                    String[] list = il3.b.list();
                    if (list == null) {
                        list = new String[0];
                    }
                    il3.e = list.length < 800;
                }
                z = il3.e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }
}
