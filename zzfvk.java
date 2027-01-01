package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfvk implements Runnable {
    final /* synthetic */ zzfvw zza;

    public zzfvk(zzfvw zzfvwVar) {
        Objects.requireNonNull(zzfvwVar);
        this.zza = zzfvwVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzy();
    }
}
