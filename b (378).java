package com.unity3d.coherence;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b implements Runnable {
    public final /* synthetic */ long a;

    public b(long j) {
        this.a = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            CoherenceBridge.warmPlugins(this.a);
        } catch (Throwable unused) {
        }
    }
}
