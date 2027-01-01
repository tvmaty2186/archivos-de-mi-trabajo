package io.adjoe.core.net;

import android.content.Context;
import android.widget.FrameLayout;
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
public final class x8 extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ PlaytimeParams b;
    public final /* synthetic */ r5 c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ FrameLayout e;
    public final /* synthetic */ PlaytimeCampaignListener f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x8(Context context, FrameLayout frameLayout, r5 r5Var, PlaytimeParams playtimeParams, PlaytimeCampaignListener playtimeCampaignListener, boolean z) {
        super(0);
        this.a = context;
        this.b = playtimeParams;
        this.c = r5Var;
        this.d = z;
        this.e = frameLayout;
        this.f = playtimeCampaignListener;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        try {
            LogTag logTag = m1.a;
            l1.a(this.a);
            c9 c9Var = new c9("request_partner_apps", d9.PUBLISHER, (Map) null, (HashMap) null, this.b, 44);
            z4 z4Var = (z4) z3.G.getValue();
            Context context = this.a;
            z4Var.getClass();
            context.getClass();
            z4Var.a(context, c9Var, null);
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Fetching campaigns.");
            logInfo.withTag(f7.a);
            logInfo.log();
            c1 c1VarB = z3.b();
            Context context2 = this.a;
            c1VarB.a(context2, this.b, this.c, new w8(context2, this.f));
            if (this.d) {
                z3.b().a(this.a, this.e);
            }
        } catch (Exception e) {
            Lazy lazy = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unexpected error");
            LogTag logTag2 = f7.a;
            logWarn.withTag(logTag2);
            logWarn.withError(e);
            logWarn.log();
            JoeLogger.Log logInfo2 = ((JoeLogger) lazy.getValue()).info("An error occurred while fetching the campaigns (6).");
            logInfo2.withTag(logTag2);
            logInfo2.log();
            this.f.onCampaignsReceivedError(new PlaytimeCampaignResponseError(new q8(e, do3.g(e, new StringBuilder("Failed to request partner apps: ")))));
        }
        return Unit.a;
    }
}
