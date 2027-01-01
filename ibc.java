package defpackage;

import android.os.Handler;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzdj;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public abstract class ibc {
    public static volatile zzdj d;
    public final vec a;
    public final y7a b;
    public volatile long c;

    public ibc(vec vecVar) {
        Preconditions.checkNotNull(vecVar);
        this.a = vecVar;
        this.b = new y7a(this, 10, vecVar, false);
    }

    public final void a() {
        this.c = 0L;
        d().removeCallbacks(this.b);
    }

    public final void b(long j) {
        a();
        if (j >= 0) {
            this.c = this.a.zzb().currentTimeMillis();
            if (d().postDelayed(this.b, j)) {
                return;
            }
            this.a.zzj().g.b("Failed to schedule delayed post. time", Long.valueOf(j));
        }
    }

    public abstract void c();

    public final Handler d() {
        zzdj zzdjVar;
        if (d != null) {
            return d;
        }
        synchronized (ibc.class) {
            try {
                if (d == null) {
                    d = new zzdj(this.a.zza().getMainLooper());
                }
                zzdjVar = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzdjVar;
    }
}
