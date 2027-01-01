package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzchq implements Runnable {
    final /* synthetic */ int zza;
    final /* synthetic */ int zzb;
    final /* synthetic */ zzchv zzc;

    public zzchq(zzchv zzchvVar, int i2, int i3) {
        this.zza = i2;
        this.zzb = i3;
        Objects.requireNonNull(zzchvVar);
        this.zzc = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zzc;
        if (zzchvVar.zzt() != null) {
            zzchvVar.zzt().zzj(this.zza, this.zzb);
        }
    }
}
