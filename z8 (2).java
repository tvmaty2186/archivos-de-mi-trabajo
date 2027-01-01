package io.adjoe.core.net;

import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class z8 extends Lambda implements Function1 {
    public final /* synthetic */ PlaytimeCampaignListener a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8(PlaytimeCampaignListener playtimeCampaignListener) {
        super(1);
        this.a = playtimeCampaignListener;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        Exception exc = (Exception) obj;
        String message = exc != null ? exc.getMessage() : null;
        JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("An error occurred while fetching campaigns (7).");
        logInfo.withTag(f7.a);
        logInfo.log();
        this.a.onCampaignsReceivedError(new PlaytimeCampaignResponseError(new cb(exc, message)));
        return Unit.a;
    }
}
