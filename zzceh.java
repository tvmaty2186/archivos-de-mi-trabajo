package com.google.android.gms.internal.ads;

import defpackage.zu5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzceh implements zzhed {
    final /* synthetic */ zu5 zza;

    public zzceh(zzcem zzcemVar, zu5 zu5Var) {
        this.zza = zu5Var;
        Objects.requireNonNull(zzcemVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        zzcem.zzc.remove(this.zza);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final /* bridge */ /* synthetic */ void zzb(Object obj) {
        zzcem.zzc.remove(this.zza);
    }
}
