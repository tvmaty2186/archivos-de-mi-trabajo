package io.adjoe.core.net;

import io.adjoe.monitoring.AsyncTimer;
import io.adjoe.sdk.studio.PlaytimeCampaignsListener;
import io.adjoe.sdk.studio.PlaytimeCampaignsResponse;
import io.adjoe.sdk.studio.PlaytimeResponseError;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class l9 implements PlaytimeCampaignsListener {
    public final /* synthetic */ PlaytimeCampaignsListener a;
    public final /* synthetic */ AsyncTimer b;

    public l9(PlaytimeCampaignsListener playtimeCampaignsListener, AsyncTimer asyncTimer) {
        this.a = playtimeCampaignsListener;
        this.b = asyncTimer;
    }

    @Override // io.adjoe.sdk.studio.PlaytimeCampaignsListener
    public final void onError(PlaytimeResponseError playtimeResponseError) {
        playtimeResponseError.getClass();
        this.a.onError(playtimeResponseError);
        this.b.finish(true);
    }

    @Override // io.adjoe.sdk.studio.PlaytimeCampaignsListener
    public final void onReceived(PlaytimeCampaignsResponse playtimeCampaignsResponse) {
        playtimeCampaignsResponse.getClass();
        this.a.onReceived(playtimeCampaignsResponse);
        AsyncTimer.DefaultImpls.finish$default(this.b, false, 1, null);
    }
}
