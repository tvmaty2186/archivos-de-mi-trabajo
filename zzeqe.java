package com.google.android.gms.internal.ads;

import android.os.Bundle;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqe extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzdkc zzc;
    private final zzeqo zzd;
    private final zzeni zze;

    public zzeqe(zzcoo zzcooVar, zzddl zzddlVar, zzdkc zzdkcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzdkcVar;
        this.zzd = zzeqoVar;
        this.zze = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final zu5 zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zzd));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zze);
        }
        zzcwd zzcwdVarZzk = this.zza.zzk();
        zzcwdVarZzk.zzd(zzddlVar.zze());
        zzcwdVarZzk.zze(this.zzc);
        zzdac zzdacVarZza = zzcwdVarZzk.zzh().zza();
        return zzdacVarZza.zzc(zzdacVarZza.zzb());
    }
}
