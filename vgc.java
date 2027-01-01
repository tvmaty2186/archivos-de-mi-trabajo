package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.measurement.zzgf;
import com.google.android.gms.measurement.internal.b;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class vgc {
    public zzgf.zzk a;
    public ArrayList b;
    public ArrayList c;
    public long d;
    public final /* synthetic */ b e;

    public vgc(b bVar) {
        this.e = bVar;
    }

    public final void a(zzgf.zzk zzkVar) {
        Preconditions.checkNotNull(zzkVar);
        this.a = zzkVar;
    }

    public final boolean b(zzgf.zzf zzfVar, long j) {
        Preconditions.checkNotNull(zzfVar);
        if (this.c == null) {
            this.c = new ArrayList();
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (this.c.isEmpty() || ((((zzgf.zzf) this.c.get(0)).zzd() / 1000) / 60) / 60 == ((zzfVar.zzd() / 1000) / 60) / 60) {
            long jZzcf = this.d + ((long) zzfVar.zzcf());
            b bVar = this.e;
            bVar.T();
            if (jZzcf < Math.max(0, ((Integer) vbc.j.a(null)).intValue())) {
                this.d = jZzcf;
                this.c.add(zzfVar);
                this.b.add(Long.valueOf(j));
                int size = this.c.size();
                bVar.T();
                if (size < Math.max(1, ((Integer) vbc.k.a(null)).intValue())) {
                    return true;
                }
            }
        }
        return false;
    }
}
