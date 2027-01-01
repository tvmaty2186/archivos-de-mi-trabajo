package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzdk implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (zzdn.zzc != null) {
            zzdn.zzc.post(zzdn.zzk);
            zzdn.zzc.postDelayed(zzdn.zzl, 200L);
        }
    }
}
