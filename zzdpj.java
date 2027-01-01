package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdpj implements zzipf {
    private final zzdpi zza;

    private zzdpj(zzdpi zzdpiVar) {
        this.zza = zzdpiVar;
    }

    public static zzdpj zzc(zzdpi zzdpiVar) {
        return new zzdpj(zzdpiVar);
    }

    @Nullable
    public final com.google.android.gms.ads.internal.client.zzbh zza() {
        return this.zza.zzb();
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzb();
    }
}
