package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class wgc {
    public final b a;
    public int b = 1;
    public long c = a();

    public wgc(b bVar) {
        this.a = bVar;
    }

    public final long a() {
        b bVar = this.a;
        Preconditions.checkNotNull(bVar);
        long jLongValue = ((Long) vbc.u.a(null)).longValue();
        long jLongValue2 = ((Long) vbc.v.a(null)).longValue();
        for (int i2 = 1; i2 < this.b; i2++) {
            jLongValue <<= 1;
            if (jLongValue >= jLongValue2) {
                break;
            }
        }
        return Math.min(jLongValue, jLongValue2) + bVar.zzb().currentTimeMillis();
    }
}
