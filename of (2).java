package io.adjoe.core.net;

import java.util.concurrent.FutureTask;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class of extends FutureTask implements Comparable {
    public final wf a;

    public of(wf wfVar) {
        super(wfVar, null);
        this.a = wfVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        of ofVar = (of) obj;
        if (ofVar == null) {
            return -1;
        }
        wf wfVar = this.a;
        wf wfVar2 = ofVar.a;
        wfVar.getClass();
        if (wfVar2 == null) {
            return -1;
        }
        if (wfVar2.n.b > wfVar.n.b) {
            return 1;
        }
        return Long.valueOf(wfVar.f).compareTo(Long.valueOf(wfVar2.f));
    }

    @Override // java.util.concurrent.FutureTask
    public final String toString() {
        return "FutureLoaderTask{loaderTask=" + this.a + '}';
    }
}
