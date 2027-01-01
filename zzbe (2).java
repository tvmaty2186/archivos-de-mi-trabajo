package com.google.android.gms.ads.internal.util;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbe {
    private final List zza = new ArrayList();
    private final List zzb = new ArrayList();
    private final List zzc = new ArrayList();

    public final zzbe zza(String str, double d, double d2) {
        List list;
        int i2 = 0;
        while (true) {
            list = this.zza;
            if (i2 >= list.size()) {
                break;
            }
            double dDoubleValue = ((Double) this.zzc.get(i2)).doubleValue();
            double dDoubleValue2 = ((Double) this.zzb.get(i2)).doubleValue();
            if (d < dDoubleValue || (dDoubleValue == d && d2 < dDoubleValue2)) {
                break;
            }
            i2++;
        }
        list.add(i2, str);
        this.zzc.add(i2, Double.valueOf(d));
        this.zzb.add(i2, Double.valueOf(d2));
        return this;
    }

    public final zzbf zzb() {
        return new zzbf(this, null);
    }

    public final /* synthetic */ List zzc() {
        return this.zza;
    }

    public final /* synthetic */ List zzd() {
        return this.zzb;
    }

    public final /* synthetic */ List zze() {
        return this.zzc;
    }
}
