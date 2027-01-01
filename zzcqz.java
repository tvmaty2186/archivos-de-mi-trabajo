package com.google.android.gms.internal.ads;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqz implements zzeiu {
    final zzipo zza;
    final zzipo zzb;
    private final zzcqc zzc;
    private final zzcqz zzd = this;

    public zzcqz(zzcqc zzcqcVar, Context context) {
        this.zzc = zzcqcVar;
        zzekc zzekcVarZzc = zzekc.zzc(zzcqcVar.zzaH);
        this.zza = zzekcVarZzc;
        this.zzb = zzeju.zza(zzcqcVar.zzf, zzfpl.zza(), zzcpw.zza, zzcqcVar.zzaG, zzekcVarZzc, zzcqcVar.zzaI, zzcpt.zza, zzcqcVar.zzG, zzcqcVar.zzF);
    }

    @Override // com.google.android.gms.internal.ads.zzeiu
    public final zzeiy zza() {
        zzcqc zzcqcVar = this.zzc;
        zzipo zzipoVar = zzcqcVar.zzp;
        zzcoq zzcoqVarZzI = zzcqcVar.zzI();
        return zzeiz.zza(zzcox.zzd(zzcqcVar.zzI()), zzfpr.zzc(), zzfpl.zzc(), zzipe.zzc(this.zzb), zzcpn.zzd(zzcoqVarZzI), this, (zzeaw) zzipoVar.zzb());
    }

    @Override // com.google.android.gms.internal.ads.zzeiu
    public final zzeja zzb() {
        return new zzcra(this.zzc, this.zzd, null);
    }
}
