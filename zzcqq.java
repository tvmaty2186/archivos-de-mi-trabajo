package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcqq implements zzech {
    private final Long zza;
    private final String zzb;
    private final zzcqc zzc;
    private final zzcqs zzd;

    public zzcqq(zzcqc zzcqcVar, zzcqs zzcqsVar, Long l, String str) {
        this.zzc = zzcqcVar;
        this.zzd = zzcqsVar;
        this.zza = l;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.ads.zzech
    public final zzecq zza() {
        long jLongValue = this.zza.longValue();
        zzcqs zzcqsVar = this.zzd;
        return zzecr.zza(jLongValue, zzcqsVar.zzd(), zzcqsVar.zza(), this.zzc, this.zzb);
    }

    @Override // com.google.android.gms.internal.ads.zzech
    public final zzecu zzb() {
        long jLongValue = this.zza.longValue();
        zzcqs zzcqsVar = this.zzd;
        return zzecv.zza(jLongValue, zzcqsVar.zzd(), zzcqsVar.zza(), this.zzc, this.zzb);
    }
}
