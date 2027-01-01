package com.crazymaple.eventtracking;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e implements Runnable {
    public final /* synthetic */ Throwable a;
    public final /* synthetic */ EventTrackingClient b;
    public final /* synthetic */ TrackingCallback c;

    public /* synthetic */ e(EventTrackingClient eventTrackingClient, TrackingCallback trackingCallback, Throwable th) {
        this.a = th;
        this.b = eventTrackingClient;
        this.c = trackingCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        EventTrackingClient.Companion companion = EventTrackingClient.INSTANCE;
        TrackingCallback trackingCallback = this.c;
        trackingCallback.getClass();
        Throwable th = this.a;
        EventTrackingClient eventTrackingClient = this.b;
        if (th == null) {
            eventTrackingClient.d(new EventTrackingClient$notifySuccess$1(trackingCallback, eventTrackingClient));
        } else {
            eventTrackingClient.f(trackingCallback, th);
        }
    }
}
