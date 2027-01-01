package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzchs implements Runnable {
    final /* synthetic */ zzchv zza;

    public zzchs(zzchv zzchvVar) {
        Objects.requireNonNull(zzchvVar);
        this.zza = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zza;
        if (zzchvVar.zzt() != null) {
            if (!zzchvVar.zzu()) {
                zzchvVar.zzt().zzk();
                zzchvVar.zzv(true);
            }
            zzchvVar.zzt().zzc();
        }
    }
}
