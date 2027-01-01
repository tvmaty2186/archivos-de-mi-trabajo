package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzggk implements zzgje {
    final zzipo zza;
    final zzipo zzb;
    final zzipo zzc;
    final zzipo zzd;
    final zzipo zze;
    private final zzgge zzf;
    private final zzggk zzg = this;

    public zzggk(zzgge zzggeVar) {
        this.zzf = zzggeVar;
        zzipo zzipoVarZza = zzipe.zza(zzgjm.zza());
        this.zza = zzipoVarZza;
        zzipo zzipoVarZza2 = zzipe.zza(zzgkr.zza(zzggeVar.zza, zzggeVar.zzc, zzggeVar.zzI, zzipoVarZza, zzggeVar.zzL, zzggeVar.zzw, zzggeVar.zzj, zzgku.zza()));
        this.zzb = zzipoVarZza2;
        zzipo zzipoVarZza3 = zzipe.zza(zzgjk.zza());
        this.zzc = zzipoVarZza3;
        zzggj zzggjVar = new zzggj(this);
        this.zzd = zzggjVar;
        this.zze = zzipe.zza(zzgjf.zza(zzggeVar.zzc, zzipoVarZza2, zzggeVar.zzI, zzggeVar.zzH, zzipoVarZza3, zzggjVar, zzggeVar.zzj));
    }

    @Override // com.google.android.gms.internal.ads.zzgje
    public final zzgim zza() {
        return (zzgim) this.zze.zzb();
    }

    public final /* synthetic */ zzgge zzb() {
        return this.zzf;
    }

    public final /* synthetic */ zzggk zzc() {
        return this.zzg;
    }
}
