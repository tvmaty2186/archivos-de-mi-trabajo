package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdqb implements zzipf {
    private final zzipo zza;

    private zzdqb(zzdqa zzdqaVar, zzipo zzipoVar) {
        this.zza = zzipoVar;
    }

    public static zzdqb zza(zzdqa zzdqaVar, zzipo zzipoVar) {
        return new zzdqb(zzdqaVar, zzipoVar);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    @Nullable
    public final /* bridge */ /* synthetic */ Object zzb() {
        return ((zzdqd) this.zza).zzb().zza();
    }
}
