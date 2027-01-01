package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzgyz extends zzgwy {
    private final zzgzb zza;

    public zzgyz(zzgzb zzgzbVar, int i2) {
        super(zzgzbVar.size(), i2);
        this.zza = zzgzbVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgwy
    public final Object zza(int i2) {
        return this.zza.get(i2);
    }
}
