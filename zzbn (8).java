package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbn {
    public static final zzbn zza = new zzbn(zzgzb.zzi());
    private final zzgzb zzb;

    static {
        String str = zzfq.zza;
        Integer.toString(0, 36);
    }

    public zzbn(List list) {
        this.zzb = zzgzb.zzp(list);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || zzbn.class != obj.getClass()) {
            return false;
        }
        return this.zzb.equals(((zzbn) obj).zzb);
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final zzgzb zza() {
        return this.zzb;
    }

    public final boolean zzb(int i2) {
        int i3 = 0;
        while (true) {
            zzgzb zzgzbVar = this.zzb;
            if (i3 >= zzgzbVar.size()) {
                return false;
            }
            zzbm zzbmVar = (zzbm) zzgzbVar.get(i3);
            if (zzbmVar.zzb() && zzbmVar.zzd() == i2) {
                return true;
            }
            i3++;
        }
    }
}
