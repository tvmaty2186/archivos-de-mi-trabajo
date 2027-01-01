package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhd implements zznv {
    final /* synthetic */ zznf zza;

    public zzhd(zznf zznfVar) {
        this.zza = zznfVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznv
    public final void zza(int i2, long j) {
        this.zza.zzb(i2, System.currentTimeMillis() - j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznv
    public final void zzb(int i2, long j, String str) {
        this.zza.zzf(i2, System.currentTimeMillis() - j, str);
    }
}
