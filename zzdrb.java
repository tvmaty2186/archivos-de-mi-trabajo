package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzdrb {

    @Nullable
    private zzbnd zza;

    public zzdrb(zzdqm zzdqmVar) {
        this.zza = zzdqmVar;
    }

    @Nullable
    public final synchronized zzbnd zza() {
        return this.zza;
    }

    public final synchronized void zzb(@Nullable zzbnd zzbndVar) {
        this.zza = zzbndVar;
    }
}
