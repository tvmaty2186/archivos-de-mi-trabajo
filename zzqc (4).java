package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzqc extends zzpx {
    final Object zza;
    int zzb;
    final /* synthetic */ zzql zzc;

    public zzqc(zzql zzqlVar, int i2) {
        Objects.requireNonNull(zzqlVar);
        this.zzc = zzqlVar;
        this.zza = zzqlVar.zza[i2];
        this.zzb = i2;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpx, java.util.Map.Entry
    public final Object getKey() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpx, java.util.Map.Entry
    public final Object getValue() {
        zza();
        int i2 = this.zzb;
        if (i2 == -1) {
            return null;
        }
        return this.zzc.zzb[i2];
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzpx, java.util.Map.Entry
    public final Object setValue(Object obj) {
        zza();
        int i2 = this.zzb;
        zzql zzqlVar = this.zzc;
        if (i2 == -1) {
            zzqlVar.zzf(this.zza, obj, false);
            return null;
        }
        Object obj2 = zzqlVar.zzb[i2];
        if (Objects.equals(obj2, obj)) {
            return obj;
        }
        zzqlVar.zzk(this.zzb, obj, false);
        return obj2;
    }

    public final void zza() {
        int i2 = this.zzb;
        if (i2 != -1) {
            zzql zzqlVar = this.zzc;
            if (i2 <= zzqlVar.zzc && Objects.equals(zzqlVar.zza[i2], this.zza)) {
                return;
            }
        }
        zzql zzqlVar2 = this.zzc;
        Object obj = this.zza;
        this.zzb = zzqlVar2.zzc(obj, zzqm.zzb(obj));
    }
}
