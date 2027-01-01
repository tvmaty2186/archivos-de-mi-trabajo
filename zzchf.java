package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzchf implements zzhed {
    final /* synthetic */ zzchh zza;

    public zzchf(zzchh zzchhVar) {
        Objects.requireNonNull(zzchhVar);
        this.zza = zzchhVar;
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zza(Throwable th) {
        this.zza.zzj().set(-1);
    }

    @Override // com.google.android.gms.internal.ads.zzhed
    public final void zzb(@Nullable Object obj) {
        this.zza.zzj().set(1);
    }
}
