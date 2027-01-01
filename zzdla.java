package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdla implements zzipf {
    private final zzdkc zza;

    private zzdla(zzdkc zzdkcVar) {
        this.zza = zzdkcVar;
    }

    public static zzdla zzc(zzdkc zzdkcVar) {
        return new zzdla(zzdkcVar);
    }

    @Nullable
    public final zzfje zza() {
        return this.zza.zzo();
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zzo();
    }
}
