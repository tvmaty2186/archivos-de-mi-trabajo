package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcho implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzchv zzc;

    public zzcho(zzchv zzchvVar, String str, String str2) {
        this.zza = str;
        this.zzb = str2;
        Objects.requireNonNull(zzchvVar);
        this.zzc = zzchvVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzchv zzchvVar = this.zzc;
        if (zzchvVar.zzt() != null) {
            zzchvVar.zzt().zzf(this.zza, this.zzb);
        }
    }
}
