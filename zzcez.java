package com.google.android.gms.internal.ads;

import android.content.Context;
import com.google.android.gms.common.util.Clock;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcez extends zzcfe {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    final zzipo zzf;
    final zzipo zzg;
    final zzipo zzh;
    private final Clock zzj;

    public zzcez(Context context, Clock clock, com.google.android.gms.ads.internal.util.zzg zzgVar, zzcfd zzcfdVar) {
        this.zzj = clock;
        zzipf zzipfVarZza = zzipg.zza(context);
        this.zza = zzipfVarZza;
        zzipf zzipfVarZza2 = zzipg.zza(zzgVar);
        this.zzb = zzipfVarZza2;
        this.zzc = zzipe.zza(zzcet.zza(zzipfVarZza, zzipfVarZza2));
        zzipf zzipfVarZza3 = zzipg.zza(clock);
        this.zzd = zzipfVarZza3;
        zzipf zzipfVarZza4 = zzipg.zza(zzcfdVar);
        this.zze = zzipfVarZza4;
        zzipo zzipoVarZza = zzipe.zza(zzcev.zza(zzipfVarZza3, zzipfVarZza2, zzipfVarZza4));
        this.zzf = zzipoVarZza;
        zzcex zzcexVarZzc = zzcex.zzc(zzipfVarZza3, zzipoVarZza);
        this.zzg = zzcexVarZzc;
        this.zzh = zzipe.zza(zzcfk.zza(zzipfVarZza, zzcexVarZzc));
    }

    @Override // com.google.android.gms.internal.ads.zzcfe
    public final zzcew zza() {
        return new zzcew(this.zzj, (zzceu) this.zzf.zzb());
    }
}
