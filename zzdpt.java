package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdpt implements zzipf {
    private final zzipo zza;
    private final zzipo zzb;
    private final zzipo zzc;
    private final zzipo zzd;
    private final zzipo zze;
    private final zzipo zzf;

    private zzdpt(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6) {
        this.zza = zzipoVar;
        this.zzb = zzipoVar2;
        this.zzc = zzipoVar3;
        this.zzd = zzipoVar4;
        this.zze = zzipoVar5;
        this.zzf = zzipoVar6;
    }

    public static zzdpt zza(zzipo zzipoVar, zzipo zzipoVar2, zzipo zzipoVar3, zzipo zzipoVar4, zzipo zzipoVar5, zzipo zzipoVar6) {
        return new zzdpt(zzipoVar, zzipoVar2, zzipoVar3, zzipoVar4, zzipoVar5, zzipoVar6);
    }

    @Override // com.google.android.gms.internal.ads.zzipu, com.google.android.gms.internal.ads.zzipt
    public final /* bridge */ /* synthetic */ Object zzb() {
        zzcoo zzcooVar = (zzcoo) this.zza.zzb();
        zzddl zzddlVarZza = ((zzddu) this.zzb).zza();
        zzdkc zzdkcVarZza = ((zzdkx) this.zzc).zza();
        zzdpi zzdpiVarZza = ((zzdpk) this.zzd).zza();
        zzdhd zzdhdVarZzb = ((zzcwp) this.zze).zzb();
        zzeqo zzeqoVar = (zzeqo) this.zzf.zzb();
        zzcxu zzcxuVarZzi = zzcooVar.zzi();
        zzcxuVarZzi.zzl(zzddlVarZza.zze());
        zzcxuVarZzi.zzm(zzdkcVarZza);
        zzcxuVarZzi.zzd(zzdpiVarZza);
        zzcxuVarZzi.zzk(new zzest(null));
        zzcxuVarZzi.zzg(new zzcyq(zzdhdVarZzb, null));
        zzcxuVarZzi.zze(new zzcwn(null));
        if (((Boolean) com.google.android.gms.ads.internal.client.zzba.zzc().zzd(zzbjr.zzeN)).booleanValue()) {
            zzcxuVarZzi.zzf(zzeqx.zza(zzeqoVar));
        }
        zzczb zzczbVarZzd = zzcxuVarZzi.zzh().zzd();
        zzipn.zzb(zzczbVarZzd);
        return zzczbVarZzd;
    }
}
