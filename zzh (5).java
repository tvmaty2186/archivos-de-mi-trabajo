package com.google.android.gms.ads.internal;

import com.google.android.gms.internal.ads.zzgaw;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzh implements zzgaw {
    final /* synthetic */ zzk zza;

    public zzh(zzk zzkVar) {
        Objects.requireNonNull(zzkVar);
        this.zza = zzkVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgaw
    public final void zza(int i2, long j) {
        this.zza.zzo().zzb(i2, System.currentTimeMillis() - j);
    }

    @Override // com.google.android.gms.internal.ads.zzgaw
    public final void zzb(int i2, long j, String str) {
        this.zza.zzo().zzf(i2, System.currentTimeMillis() - j, str);
    }
}
