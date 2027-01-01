package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfze implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (zzfzh.zzc != null) {
            zzfzh.zzc.post(zzfzh.zzk);
            zzfzh.zzc.postDelayed(zzfzh.zzl, 200L);
        }
    }
}
