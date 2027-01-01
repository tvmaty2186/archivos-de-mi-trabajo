package com.google.ads.interactivemedia.v3.internal;

import defpackage.ij6;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzuf extends zzsr.zzf implements Runnable {
    private final Runnable zza;

    public zzuf(Runnable runnable) {
        runnable.getClass();
        this.zza = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.zza.run();
        } catch (Throwable th) {
            zzb(th);
            throw th;
        }
    }

    @Override // com.google.ads.interactivemedia.v3.internal.zzsr
    public final String zzd() {
        String string = this.zza.toString();
        return ij6.q(new StringBuilder(string.length() + 7), "task=[", string, "]");
    }
}
