package com.google.android.gms.internal.ads;

import android.os.Bundle;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqk extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzdkc zzc;
    private final zzeqo zzd;
    private final zzfmc zze;
    private final zzeni zzf;

    public zzeqk(zzcoo zzcooVar, zzddl zzddlVar, zzdkc zzdkcVar, zzfmc zzfmcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzdkcVar;
        this.zze = zzfmcVar;
        this.zzd = zzeqoVar;
        this.zzf = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final zu5 zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzfmc zzfmcVar;
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeJ)).booleanValue() && (zzfmcVar = this.zze) != null) {
            zzddlVar.zzf(zzfmcVar);
        }
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzf);
        }
        zzdxb zzdxbVarZzp = this.zza.zzp();
        zzdxbVarZzp.zzd(zzddlVar.zze());
        zzdxbVarZzp.zze(this.zzc);
        zzdac zzdacVarZza = zzdxbVarZzp.zzh().zza();
        return zzdacVarZza.zzc(zzdacVarZza.zzb());
    }
}
