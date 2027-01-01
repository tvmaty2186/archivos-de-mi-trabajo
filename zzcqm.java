package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqm implements zzfig {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    private final Context zzg;
    private final com.google.android.gms.ads.internal.client.zzr zzh;
    private final String zzi;
    private final zzcqc zzj;

    public zzcqm(zzcqc zzcqcVar, Context context, String str, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzj = zzcqcVar;
        this.zzg = context;
        this.zzh = zzrVar;
        this.zzi = str;
        zzipf zzipfVarZza = zzipg.zza(context);
        this.zza = zzipfVarZza;
        zzipf zzipfVarZza2 = zzipg.zza(zzrVar);
        this.zzb = zzipfVarZza2;
        zzipo zzipoVarZza = zzipe.zza(zzeuo.zza(zzcqcVar.zzp));
        this.zzc = zzipoVarZza;
        zzipo zzipoVarZza2 = zzipe.zza(zzeut.zza());
        this.zzd = zzipoVarZza2;
        zzipo zzipoVarZza3 = zzipe.zza(zzdjk.zza());
        this.zze = zzipoVarZza3;
        this.zzf = zzipe.zza(zzfie.zza(zzipfVarZza, zzcqcVar.zza, zzipfVarZza2, zzcqcVar.zzaf, zzipoVarZza, zzipoVarZza2, zzfml.zza(), zzipoVarZza3));
    }

    @Override // com.google.android.gms.internal.ads.zzfig
    public final zzetr zza() {
        zzfid zzfidVar = (zzfid) this.zzf.zzb();
        zzeun zzeunVar = (zzeun) this.zzc.zzb();
        zzcqc zzcqcVar = this.zzj;
        zzipo zzipoVar = zzcqcVar.zzp;
        return new zzetr(this.zzg, this.zzh, this.zzi, zzfidVar, zzeunVar, zzcpn.zzd(zzcqcVar.zzI()), (zzeaw) zzipoVar.zzb());
    }
}
