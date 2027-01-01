package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzcyq {
    private final zzdhd zza;

    @Nullable
    private final zzdji zzb;

    public zzcyq(zzdhd zzdhdVar, @Nullable zzdji zzdjiVar) {
        this.zza = zzdhdVar;
        this.zzb = zzdjiVar;
    }

    public final zzdhd zza() {
        return this.zza;
    }

    public final zzdmb zzb() {
        zzdji zzdjiVar = this.zzb;
        return zzdjiVar != null ? new zzdmb(zzdjiVar, zzcgv.zzh) : new zzdmb(new zzcyp(this), zzcgv.zzh);
    }

    @Nullable
    public final zzdji zzc() {
        return this.zzb;
    }
}
