package com.vungle.ads.internal.task;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class q implements Runnable {
    public WeakReference a;

    public q(WeakReference weakReference) {
        weakReference.getClass();
        this.a = weakReference;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = (r) this.a.get();
        if (rVar != null) {
            rVar.a();
        }
    }
}
