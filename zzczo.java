package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzczo {
    private final zzfmb zza;
    private final zzflq zzb;
    private final String zzc;

    public zzczo(zzfmb zzfmbVar, zzflq zzflqVar, @Nullable String str) {
        this.zza = zzfmbVar;
        this.zzb = zzflqVar;
        this.zzc = str == null ? "com.google.ads.mediation.admob.AdMobAdapter" : str;
    }

    public final zzfmb zza() {
        return this.zza;
    }

    public final zzflq zzb() {
        return this.zzb;
    }

    public final zzflt zzc() {
        return this.zza.zzb.zzb;
    }

    public final String zzd() {
        return this.zzc;
    }
}
