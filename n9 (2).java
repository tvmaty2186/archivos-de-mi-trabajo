package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeOpenStoreListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class n9 implements PlaytimeOpenStoreListener {
    public final /* synthetic */ PlaytimeOpenStoreListener a;
    public final /* synthetic */ AsyncTimer b;

    public n9(PlaytimeOpenStoreListener playtimeOpenStoreListener, AsyncTimer asyncTimer) {
        this.a = playtimeOpenStoreListener;
        this.b = asyncTimer;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenStoreListener
    public final void onAlreadyClicking() {
        this.a.onAlreadyClicking();
        this.b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenStoreListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        this.a.onError(playtimeResponseError);
        this.b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenStoreListener
    public final void onFinished() {
        this.a.onFinished();
        AsyncTimer.DefaultImpls.finish$default(this.b, false, 1, null);
    }
}
