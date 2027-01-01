package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdwu implements zzbrm {
    private final zzdfj zza;

    @Nullable
    private final zzcdf zzb;
    private final String zzc;
    private final String zzd;

    public zzdwu(zzdfj zzdfjVar, zzflq zzflqVar) {
        this.zza = zzdfjVar;
        this.zzb = zzflqVar.zzl;
        this.zzc = zzflqVar.zzj;
        this.zzd = zzflqVar.zzk;
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zza() {
        this.zza.zzd();
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zzb(@Nullable zzcdf zzcdfVar) {
        int i2;
        String str;
        zzcdf zzcdfVar2 = this.zzb;
        if (zzcdfVar2 != null) {
            zzcdfVar = zzcdfVar2;
        }
        if (zzcdfVar != null) {
            str = zzcdfVar.zza;
            i2 = zzcdfVar.zzb;
        } else {
            i2 = 1;
            str = "";
        }
        this.zza.zze(new zzccq(str, i2), this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.ads.zzbrm
    public final void zzc() {
        this.zza.zzf();
    }
}
