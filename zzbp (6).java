package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbp implements zzbm {
    private final zzh zza;
    private final String zzb;

    public zzbp(zzh zzhVar, String str) {
        this.zza = zzhVar;
        this.zzb = str;
    }

    @Override // com.google.android.gms.internal.measurement.zzbm
    public final zzh zza(zzaq zzaqVar) {
        this.zza.zza(this.zzb, zzaqVar);
        return this.zza;
    }
}
