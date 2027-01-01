package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbx implements Runnable {
    final /* synthetic */ float zza;
    final /* synthetic */ zzby zzb;

    public zzbx(zzby zzbyVar, float f) {
        this.zza = f;
        Objects.requireNonNull(zzbyVar);
        this.zzb = zzbyVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzg().zzf(this.zza);
    }
}
