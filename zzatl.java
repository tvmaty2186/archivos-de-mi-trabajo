package com.google.android.gms.internal.ads;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzatl implements Runnable {
    final /* synthetic */ zzaua zza;
    final /* synthetic */ zzatm zzb;

    public zzatl(zzatm zzatmVar, zzaua zzauaVar) {
        this.zza = zzauaVar;
        Objects.requireNonNull(zzatmVar);
        this.zzb = zzatmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zzb.zzb().put(this.zza);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
