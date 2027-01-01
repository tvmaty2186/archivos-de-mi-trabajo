package io.adjoe.core.net;

import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class h5 implements PlaytimePartnerApp.ClickListener {
    public final /* synthetic */ PlaytimeExecuteEngagementListener a;

    public h5(PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        this.a = playtimeExecuteEngagementListener;
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onAlreadyClicking() {
        this.a.onAlreadyEngaging();
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onError(Exception exc) {
        Unit unit;
        if (exc != null) {
            this.a.onError(new PlaytimeResponseError(exc));
            unit = Unit.a;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.a.onError(null);
        }
    }

    @Override // io.adjoe.sdk.internal.PlaytimePartnerApp.ClickListener
    public final void onFinished() {
        this.a.onFinished();
    }
}
