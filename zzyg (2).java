package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzyg extends zzabm {
    private final zzbg zza;

    public zzyg(zzabk zzabkVar, zzbg zzbgVar) {
        super(zzabkVar);
        this.zza = zzbgVar;
    }

    @Override // com.google.android.gms.internal.ads.zzabm
    public final boolean equals(@Nullable Object obj) {
        if (super.equals(obj) && (obj instanceof zzyg)) {
            return this.zza.equals(((zzyg) obj).zza);
        }
        return false;
    }

    @Override // com.google.android.gms.internal.ads.zzabm
    public final int hashCode() {
        return this.zza.hashCode() + (super.hashCode() * 31);
    }

    @Override // com.google.android.gms.internal.ads.zzabm, com.google.android.gms.internal.ads.zzabp
    public final zzbg zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzabm, com.google.android.gms.internal.ads.zzabp
    public final zzv zzb(int i2) {
        return this.zza.zza(zzd().zzf(i2));
    }

    @Override // com.google.android.gms.internal.ads.zzabm, com.google.android.gms.internal.ads.zzabk
    public final zzv zzc() {
        return this.zza.zza(zzd().zzh());
    }
}
