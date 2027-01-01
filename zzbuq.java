package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzbuq implements zzche {
    final /* synthetic */ zzbus zza;

    public zzbuq(zzbus zzbusVar) {
        Objects.requireNonNull(zzbusVar);
        this.zza = zzbusVar;
    }

    @Override // com.google.android.gms.internal.ads.zzche
    public final /* bridge */ /* synthetic */ void zza(Object obj) {
        com.google.android.gms.ads.internal.util.zze.zza("Releasing engine reference.");
        this.zza.zzb().zzb();
    }
}
