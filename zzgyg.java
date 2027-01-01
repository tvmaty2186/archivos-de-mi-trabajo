package com.google.android.gms.internal.ads;

import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgyg extends zzgxs {
    final /* synthetic */ zzgyi zza;
    private final Object zzb;
    private int zzc;

    public zzgyg(zzgyi zzgyiVar, int i2) {
        Objects.requireNonNull(zzgyiVar);
        this.zza = zzgyiVar;
        this.zzb = zzgyiVar.zzo(i2);
        this.zzc = i2;
    }

    private final void zza() {
        int i2 = this.zzc;
        if (i2 != -1) {
            zzgyi zzgyiVar = this.zza;
            if (i2 < zzgyiVar.size() && Objects.equals(this.zzb, zzgyiVar.zzo(this.zzc))) {
                return;
            }
        }
        this.zzc = this.zza.zzi(this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzgxs, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzgxs, java.util.Map.Entry
    public final Object getValue() {
        zzgyi zzgyiVar = this.zza;
        Map mapZzc = zzgyiVar.zzc();
        if (mapZzc != null) {
            return mapZzc.get(this.zzb);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        return zzgyiVar.zzp(i2);
    }

    @Override // com.google.android.gms.internal.ads.zzgxs, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zzgyi zzgyiVar = this.zza;
        Map mapZzc = zzgyiVar.zzc();
        if (mapZzc != null) {
            return mapZzc.put(this.zzb, obj);
        }
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            zzgyiVar.put(this.zzb, obj);
            return null;
        }
        Object objZzp = zzgyiVar.zzp(i2);
        zzgyiVar.zzq(this.zzc, obj);
        return objZzp;
    }
}
