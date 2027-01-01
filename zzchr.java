package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzchr implements Runnable {
    final /* synthetic */ zzchv zza;

    public zzchr(zzchv zzchvVar) {
        Objects.requireNonNull(zzchvVar);
        this.zza = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zza;
        if (zzchvVar.zzt() != null) {
            zzchvVar.zzt().zzd();
            zzchvVar.zzt().zzh();
        }
    }
}
