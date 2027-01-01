package com.google.android.gms.internal.ads;

import android.os.Bundle;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqi extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzest zzc;
    private final zzdkc zzd;
    private final zzeqo zze;
    private final zzeni zzf;

    public zzeqi(zzcoo zzcooVar, zzddl zzddlVar, zzest zzestVar, zzdkc zzdkcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzestVar;
        this.zzd = zzdkcVar;
        this.zze = zzeqoVar;
        this.zzf = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final zu5 zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zze));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzf);
        }
        zzdoq zzdoqVarZzm = this.zza.zzm();
        zzdoqVarZzm.zze(zzddlVar.zze());
        zzdoqVarZzm.zzf(this.zzd);
        zzdoqVarZzm.zzd(this.zzc);
        zzdac zzdacVarZzb = zzdoqVarZzm.zzh().zzb();
        return zzdacVarZzb.zzc(zzdacVarZzb.zzb());
    }
}
