package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqd extends zzpx {
    final zzql zza;
    final Object zzb;
    int zzc;

    public zzqd(zzql zzqlVar, int i2) {
        this.zza = zzqlVar;
        this.zzb = zzqlVar.zzb[i2];
        this.zzc = i2;
    }

    private final void zza() {
        int i2 = this.zzc;
        if (i2 != -1) {
            zzql zzqlVar = this.zza;
            if (i2 <= zzqlVar.zzc && Objects.equals(this.zzb, zzqlVar.zzb[i2])) {
                return;
            }
        }
        zzql zzqlVar2 = this.zza;
        Object obj = this.zzb;
        this.zzc = zzqlVar2.zzd(obj, zzqm.zzb(obj));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpx, java.util.Map.Entry
    public final Object getKey() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpx, java.util.Map.Entry
    public final Object getValue() {
        zza();
        int i2 = this.zzc;
        if (i2 == -1) {
            return null;
        }
        return this.zza.zza[i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpx, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zza();
        int i2 = this.zzc;
        zzql zzqlVar = this.zza;
        if (i2 == -1) {
            zzqlVar.zzg(this.zzb, obj, false);
            return null;
        }
        Object obj2 = zzqlVar.zza[i2];
        if (Objects.equals(obj2, obj)) {
            return obj;
        }
        zzqlVar.zzl(this.zzc, obj, false);
        return obj2;
    }
}
