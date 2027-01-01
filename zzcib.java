package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzcib implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzcif zzb;

    public zzcib(zzcif zzcifVar, boolean z) {
        this.zza = z;
        Objects.requireNonNull(zzcifVar);
        this.zzb = zzcifVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzI("windowVisibilityChanged", new String[]{"isVisible", String.valueOf(this.zza)});
    }
}
