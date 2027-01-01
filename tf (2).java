package io.adjoe.core.net;

import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class tf extends TimerTask {
    public final /* synthetic */ wf a;

    public tf(wf wfVar) {
        this.a = wfVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            mf mfVar = xf.c;
            if (mfVar.getQueue().isEmpty() && mfVar.getActiveCount() <= 0) {
                this.a.b();
                this.a.p.set(null);
                synchronized (this.a.f3067h) {
                    this.a.f3067h.notifyAll();
                }
                return;
            }
            this.a.q.set(null);
            this.a.p.set(null);
            synchronized (this.a.f3067h) {
                this.a.f3067h.notifyAll();
            }
        } catch (Throwable th) {
            synchronized (this.a.f3067h) {
                this.a.f3067h.notifyAll();
                throw th;
            }
        }
    }
}
