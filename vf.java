package io.adjoe.core.net;

import java.util.TimerTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class vf extends TimerTask {
    public final /* synthetic */ wf a;

    public vf(wf wfVar) {
        this.a = wfVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        xf.b.post(new uf(this));
    }
}
