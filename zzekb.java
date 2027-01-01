package com.google.android.gms.internal.ads;

import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzekb {
    private final zzcca zza;

    public zzekb(zzcca zzccaVar) {
        this.zza = zzccaVar;
    }

    public final void zza() {
        zu5 zu5VarZza = this.zza.zza();
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zziT)).booleanValue()) {
            zzcgy.zzb(zu5VarZza, "persistFlags");
        } else {
            zzcgy.zza(zu5VarZza, "persistFlags", zzcgv.zzh);
        }
    }
}
