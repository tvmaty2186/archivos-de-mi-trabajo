package io.bidmachine;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class w implements SessionManager.Observer {
    public final /* synthetic */ x a;

    public w(x xVar) {
        this.a = xVar;
    }

    @Override // io.bidmachine.SessionManager.Observer
    public final void onSessionEvent(SessionManager.Status status) {
        if (status != SessionManager.Status.START) {
            return;
        }
        this.a.c();
    }
}
