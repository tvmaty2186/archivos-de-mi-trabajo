package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfxl implements Runnable {
    final /* synthetic */ float zza;
    final /* synthetic */ zzfxm zzb;

    public zzfxl(zzfxm zzfxmVar, float f) {
        this.zza = f;
        Objects.requireNonNull(zzfxmVar);
        this.zzb = zzfxmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzg().zzf(this.zza);
    }
}
