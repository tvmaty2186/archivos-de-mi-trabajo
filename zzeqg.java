package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzeqg extends zzeqd {
    private final zzcoo zza;
    private final zzddl zzb;
    private final zzest zzc;
    private final zzdkc zzd;
    private final zzdpi zze;
    private final zzdhd zzf;

    @Nullable
    private final ViewGroup zzg;

    @Nullable
    private final zzdji zzh;
    private final zzeqo zzi;
    private final zzeni zzj;

    public zzeqg(zzcoo zzcooVar, zzddl zzddlVar, zzest zzestVar, zzdkc zzdkcVar, zzdpi zzdpiVar, zzdhd zzdhdVar, @Nullable ViewGroup viewGroup, @Nullable zzdji zzdjiVar, zzeqo zzeqoVar, zzeni zzeniVar) {
        this.zza = zzcooVar;
        this.zzb = zzddlVar;
        this.zzc = zzestVar;
        this.zzd = zzdkcVar;
        this.zze = zzdpiVar;
        this.zzf = zzdhdVar;
        this.zzg = viewGroup;
        this.zzh = zzdjiVar;
        this.zzi = zzeqoVar;
        this.zzj = zzeniVar;
    }

    @Override // com.google.android.gms.internal.ads.zzeqd
    public final zu5 zzc(zzfmj zzfmjVar, Bundle bundle, zzflq zzflqVar, zzfmb zzfmbVar) {
        zzddl zzddlVar = this.zzb;
        zzddlVar.zzb(zzfmjVar);
        zzddlVar.zzc(bundle);
        zzddlVar.zzd(new zzddf(zzfmbVar, zzflqVar, this.zzi));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeK)).booleanValue()) {
            zzddlVar.zzg(this.zzj);
        }
        zzcxu zzcxuVarZzi = this.zza.zzi();
        zzcxuVarZzi.zzl(zzddlVar.zze());
        zzcxuVarZzi.zzm(this.zzd);
        zzcxuVarZzi.zzk(this.zzc);
        zzcxuVarZzi.zzd(this.zze);
        zzcxuVarZzi.zzg(new zzcyq(this.zzf, this.zzh));
        zzcxuVarZzi.zze(new zzcwn(this.zzg));
        zzdac zzdacVarZzc = zzcxuVarZzi.zzh().zzc();
        return zzdacVarZzc.zzc(zzdacVarZzc.zzb());
    }
}
