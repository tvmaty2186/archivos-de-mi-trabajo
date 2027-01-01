package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeOpenInstalledCampaignListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class o9 implements PlaytimeOpenInstalledCampaignListener {
    public final /* synthetic */ AsyncTimer a;
    public final /* synthetic */ PlaytimeOpenInstalledCampaignListener b;

    public o9(AsyncTimer asyncTimer, PlaytimeOpenInstalledCampaignListener playtimeOpenInstalledCampaignListener) {
        this.a = asyncTimer;
        this.b = playtimeOpenInstalledCampaignListener;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenInstalledCampaignListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        this.a.finish(true);
        this.b.onError(playtimeResponseError);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeOpenInstalledCampaignListener
    public final void onOpened() {
        AsyncTimer.DefaultImpls.finish$default(this.a, false, 1, null);
        this.b.onOpened();
    }
}
