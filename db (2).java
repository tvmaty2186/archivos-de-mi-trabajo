package io.adjoe.core.net;

import android.content.Context;
import io.adjoe.logger.JoeLogger;
import io.adjoe.sdk.internal.PlaytimePartnerApp;
import io.adjoe.sdk.studio.PlaytimeCampaign;
import io.adjoe.sdk.studio.PlaytimeEngagementType;
import io.adjoe.sdk.studio.PlaytimeExecuteEngagementListener;
import io.adjoe.sdk.studio.PlaytimeResponseError;
import io.adjoe.sdk.studio.PlaytimeStudio;
import io.adjoe.sdk.studio.PlaytimeStudioException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class db extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimeCampaign b;
    public final /* synthetic */ PlaytimeEngagementType c;
    public final /* synthetic */ PlaytimeExecuteEngagementListener d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public db(Context context, PlaytimeCampaign playtimeCampaign, PlaytimeEngagementType playtimeEngagementType, PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener) {
        super(0);
        this.a = context;
        this.b = playtimeCampaign;
        this.c = playtimeEngagementType;
        this.d = playtimeExecuteEngagementListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        io.adjoe.sdk.internal.j jVar = PlaytimeStudio.a;
        Context context = this.a;
        PlaytimeCampaign playtimeCampaign = this.b;
        PlaytimeEngagementType playtimeEngagementType = this.c;
        PlaytimeExecuteEngagementListener playtimeExecuteEngagementListener = this.d;
        jVar.getClass();
        context.getClass();
        playtimeCampaign.getClass();
        playtimeEngagementType.getClass();
        playtimeExecuteEngagementListener.getClass();
        jVar.a();
        String str = playtimeCampaign.appID;
        PlaytimePartnerApp playtimePartnerApp = (PlaytimePartnerApp) jVar.b.get(str);
        if (playtimePartnerApp == null) {
            playtimeExecuteEngagementListener.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.MISSING_CAMPAIGN_UUID.m678getThrowable()));
        } else {
            l5 l5Var = (l5) jVar.g.getValue();
            l5Var.getClass();
            context.getClass();
            str.getClass();
            playtimeEngagementType.getClass();
            playtimeExecuteEngagementListener.getClass();
            int i2 = c5.a[playtimeEngagementType.ordinal()];
            if (i2 == 1) {
                boolean z = l5Var.d.a.get("config_EnableViewTracking", false);
                l5Var.b.a(context, new c9("view_tracking_method_triggered", d9.USER));
                i5 i5Var = new i5(l5Var, context, str, playtimePartnerApp, playtimeExecuteEngagementListener);
                j5 j5Var = new j5(playtimeExecuteEngagementListener);
                if (!z) {
                    JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("View Tracking feature is not enabled");
                    logInfo.withTag(f7.z);
                    logInfo.log();
                    j5Var.invoke();
                } else if (l5Var.c.a(str)) {
                    j5Var.invoke();
                } else {
                    i5Var.invoke();
                }
            } else if (i2 == 2) {
                if (l5Var.d.a.get("config_UseEngagedClicks", false)) {
                    playtimePartnerApp.executeEngagementClick(context, new h5(playtimeExecuteEngagementListener));
                } else {
                    playtimeExecuteEngagementListener.onError(new PlaytimeResponseError(PlaytimeStudioException.Errors.ENGAGED_CLICKS_NOT_ALLOWED.m678getThrowable()));
                }
            }
        }
        return Unit.a;
    }
}
