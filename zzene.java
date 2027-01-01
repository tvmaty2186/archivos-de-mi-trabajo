package com.google.android.gms.internal.ads;

import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzene implements zzend {
    public final zzend zza;
    private final zzgvq zzb;

    public zzene(zzend zzendVar, zzgvq zzgvqVar) {
        this.zza = zzendVar;
        this.zzb = zzgvqVar;
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final boolean zza(zzfmb zzfmbVar, zzflq zzflqVar) {
        return this.zza.zza(zzfmbVar, zzflqVar);
    }

    @Override // com.google.android.gms.internal.ads.zzend
    public final zu5 zzb(zzfmb zzfmbVar, zzflq zzflqVar) {
        return zzheh.zzk(this.zza.zzb(zzfmbVar, zzflqVar), this.zzb, zzcgv.zza);
    }
}
