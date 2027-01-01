package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeDeeplinkListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class m9 implements PlaytimeDeeplinkListener {
    public final /* synthetic */ PlaytimeDeeplinkListener a;
    public final /* synthetic */ AsyncTimer b;

    public m9(PlaytimeDeeplinkListener playtimeDeeplinkListener, AsyncTimer asyncTimer) {
        this.a = playtimeDeeplinkListener;
        this.b = asyncTimer;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeDeeplinkListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        this.a.onError(playtimeResponseError);
        this.b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeDeeplinkListener
    public final void onOpened() {
        this.a.onOpened();
        AsyncTimer.DefaultImpls.finish$default(this.b, false, 1, null);
    }
}
