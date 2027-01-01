package defpackage;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.b;
import com.google.android.gms.measurement.internal.zzap;
import com.google.android.gms.measurement.internal.zzjj$zza;
import com.google.android.gms.measurement.internal.zzp;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class rec implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ rec(int i2, Object obj, Object obj2) {
        this.a = i2;
        this.c = obj2;
        this.b = obj;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        int i2 = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (i2) {
            case 0:
                b bVar = ((pec) obj2).a;
                bVar.e0();
                kac kacVar = bVar.c;
                b.w(kacVar);
                return kacVar.R0((String) obj);
            case 1:
                b bVar2 = ((pec) obj2).a;
                bVar2.e0();
                return new zzap(bVar2.c(((zzp) obj).zza));
            default:
                b bVar3 = (b) obj2;
                zzp zzpVar = (zzp) obj;
                xec xecVarI = bVar3.I((String) Preconditions.checkNotNull(zzpVar.zza));
                zzjj$zza zzjj_zza = zzjj$zza.ANALYTICS_STORAGE;
                if (xecVarI.i(zzjj_zza) && xec.f(100, zzpVar.zzt).i(zzjj_zza)) {
                    return bVar3.j(zzpVar).g();
                }
                bVar3.zzj().o.a("Analytics storage consent denied. Returning null app instance id");
                return null;
        }
    }
}
