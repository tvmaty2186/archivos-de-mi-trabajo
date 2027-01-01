package com.google.ads.interactivemedia.v3.internal;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzdi implements Runnable {
    final /* synthetic */ zzdn zza;

    public zzdi(zzdn zzdnVar) {
        Objects.requireNonNull(zzdnVar);
        this.zza = zzdnVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh().zzc();
    }
}
