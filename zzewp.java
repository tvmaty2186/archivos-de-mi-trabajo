package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzewp {
    private final AtomicBoolean zza = new AtomicBoolean(false);

    @Nullable
    private zzewo zzb;

    public final void zza(boolean z) {
        this.zza.set(true);
    }

    public final boolean zzb() {
        return this.zza.get();
    }

    public final void zzc(zzewo zzewoVar) {
        this.zzb = zzewoVar;
    }

    @Nullable
    public final zzewo zzd() {
        return this.zzb;
    }
}
