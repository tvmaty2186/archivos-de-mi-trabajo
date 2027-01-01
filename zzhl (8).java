package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzhl implements zznv {
    final /* synthetic */ zzho zza;

    public zzhl(zzho zzhoVar) {
        Objects.requireNonNull(zzhoVar);
        this.zza = zzhoVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznv
    public final void zza(int i2, long j) {
        this.zza.zzn().zzb(i2, System.currentTimeMillis() - j);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zznv
    public final void zzb(int i2, long j, String str) {
        this.zza.zzn().zzf(i2, System.currentTimeMillis() - j, str);
    }
}
