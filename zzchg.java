package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzchg implements zzhed {
    final /* synthetic */ zzche zza;
    final /* synthetic */ zzchc zzb;

    public zzchg(zzchh zzchhVar, zzche zzcheVar, zzchc zzchcVar) {
        this.zza = zzcheVar;
        this.zzb = zzchcVar;
        Objects.requireNonNull(zzchhVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zzb.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(@Nullable Object obj) {
        this.zza.zza(obj);
    }
}
