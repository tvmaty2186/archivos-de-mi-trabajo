package com.google.android.gms.internal.ads;

import android.os.Bundle;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqb extends zzeqd {
    private final zzcoo zza;
    private final zzdpi zzb;
    private final zzddl zzc;
    private final zzdkc zzd;
    private final zzeqo zze;
    private final zzeni zzf;

    public zzeqb(zzcoo zzcooVar, zzdpi zzdpiVar, zzddl zzddlVar, zzdkc zzdkcVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzdpiVar;
        this.zzc = zzddlVar;
        this.zzd = zzdkcVar;
        this.zze = zzeqoVar;
        this.zzf = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final zu5 zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzc;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zze));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzf);
        }
        zzdpm zzdpmVarZzo = this.zza.zzo();
        zzdpmVarZzo.zzf(zzddlVar.zze());
        zzdpmVarZzo.zzg(this.zzd);
        zzdpmVarZzo.zze(this.zzb);
        zzdpmVarZzo.zzd(new zzcwn(null));
        zzdac zzdacVarZza = zzdpmVarZzo.zzh().zza();
        return zzdacVarZza.zzc(zzdacVarZza.zzb());
    }
}
