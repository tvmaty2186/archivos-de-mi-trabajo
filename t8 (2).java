package io.adjoe.core.net;

import android.content.Context;
import defpackage.do3;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.PlaytimeCampaignListener;
import io.adjoe.sdk.custom.PlaytimeCampaignResponseError;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class t8 extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimeParams b;
    public final /* synthetic */ r5 c;
    public final /* synthetic */ PlaytimeCampaignListener d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(Context context, r5 r5Var, PlaytimeParams playtimeParams, PlaytimeCampaignListener playtimeCampaignListener) {
        super(0);
        this.a = context;
        this.b = playtimeParams;
        this.c = r5Var;
        this.d = playtimeCampaignListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            LogTag logTag = m1.a;
            l1.a(this.a);
            c9 c9Var = new c9("request_installed_partner_apps", d9.PUBLISHER, (Map) null, (HashMap) null, this.b, 44);
            z4 z4Var = (z4) z3.G.getValue();
            Context context = this.a;
            z4Var.getClass();
            context.getClass();
            z4Var.a(context, c9Var, null);
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Requesting installed partner apps.");
            logInfo.withTag(f7.a);
            logInfo.log();
            z3.b().a(this.a, this.c, this.d);
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unexpected error");
            LogTag logTag2 = f7.a;
            logWarn.withTag(logTag2);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo2 = ((JoeLogger) lazy.getValue()).info("An error occurred while requesting the installed partner apps.");
            logInfo2.withTag(logTag2);
            logInfo2.log();
            this.d.onCampaignsReceivedError(new PlaytimeCampaignResponseError(new q8(e, do3.g(e, new StringBuilder("Failed to get installed campaigns: ")))));
        }
        return Unit.a;
    }
}
