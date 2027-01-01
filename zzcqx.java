package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqx implements zzfjw {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    private final zzcqc zzh;

    public zzcqx(zzcqc zzcqcVar, Context context, String str, com.google.android.gms.ads.internal.client.zzr zzrVar) {
        this.zzh = zzcqcVar;
        zzipf zzipfVarZza = zzipg.zza(context);
        this.zza = zzipfVarZza;
        zzipf zzipfVarZza2 = zzipg.zza(zzrVar);
        this.zzb = zzipfVarZza2;
        zzipf zzipfVarZza3 = zzipg.zza(str);
        this.zzc = zzipfVarZza3;
        zzipo zzipoVar = zzcqcVar.zzp;
        zzipo zzipoVarZza = zzipe.zza(zzeuo.zza(zzipoVar));
        this.zzd = zzipoVarZza;
        zzipo zzipoVarZza2 = zzipe.zza(zzfkv.zza(zzcqcVar.zzbz));
        this.zze = zzipoVarZza2;
        zzipo zzipoVarZza3 = zzipe.zza(zzfju.zza(zzipfVarZza, zzcqcVar.zza, zzcqcVar.zzaf, zzipoVarZza, zzipoVarZza2, zzfml.zza()));
        this.zzf = zzipoVarZza3;
        this.zzg = zzipe.zza(zzeuw.zza(zzipfVarZza, zzipfVarZza2, zzipfVarZza3, zzipoVarZza3, zzipoVarZza, zzipoVarZza2, zzcqcVar.zzi, zzcqcVar.zzai, zzipoVar));
    }

    @Override // com.google.android.gms.internal.ads.zzfjw
    public final zzeuv zza() {
        return (zzeuv) this.zzg.zzb();
    }
}
