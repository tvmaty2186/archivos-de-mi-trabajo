package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzddq implements zzipf {
    private final zzddm zza;

    private zzddq(zzddm zzddmVar) {
        this.zza = zzddmVar;
    }

    public static zzddq zzc(zzddm zzddmVar) {
        return new zzddq(zzddmVar);
    }

    @Nullable
    public final zzddf zza() {
        return this.zza.zze();
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* synthetic */ Object zzb() {
        return this.zza.zze();
    }
}
