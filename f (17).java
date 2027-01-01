package io.adjoe.sdk.internal;

import android.content.Context;
import defpackage.qub;
import defpackage.wd0;
import io.adjoe.core.net.bb;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.d1;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.ed;
import io.adjoe.core.net.h7;
import io.adjoe.core.net.md;
import io.adjoe.core.net.n7;
import io.adjoe.core.net.u4;
import io.adjoe.core.net.yf;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.CampaignEngagementType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class f implements ed {
    public final /* synthetic */ CampaignEngagementType a;
    public final /* synthetic */ Context b;
    public final /* synthetic */ PlaytimeParams c;
    public final /* synthetic */ PlaytimePartnerApp.ClickListener d;
    public final /* synthetic */ g e;

    public f(g gVar, CampaignEngagementType campaignEngagementType, Context context, PlaytimeParams playtimeParams, PlaytimePartnerApp.ClickListener clickListener) {
        this.e = gVar;
        this.a = campaignEngagementType;
        this.b = context;
        this.c = playtimeParams;
        this.d = clickListener;
    }

    public final Unit a(PlaytimeParams playtimeParams, Context context, Boolean bool) {
        g gVar = this.e;
        boolean zBooleanValue = bool.booleanValue();
        gVar.getClass();
        String str = !zBooleanValue ? "campaign_s2s_click_no_playstore" : "campaign_s2s_click";
        HashMap map = new HashMap();
        map.put("ClickAppId", gVar.b);
        ((z4) z3.G.getValue()).a(context, new c9(str, d9.USER, map, new HashMap(), playtimeParams));
        return Unit.a;
    }

    @Override // io.adjoe.core.net.ed
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void a(md mdVar) {
        try {
            if (this.a == CampaignEngagementType.Click.INSTANCE) {
                boolean zBooleanValue = mdVar.c.booleanValue();
                Context context = this.b;
                if (h7.a == null) {
                    h7.a = new h7(context.getApplicationContext());
                }
                WeakReference weakReference = h7.b;
                if (weakReference == null || weakReference.get() == null || h7.b.isEnqueued()) {
                    h7.b = new WeakReference(context);
                }
                h7 h7Var = h7.a;
                String str = mdVar.a;
                String str2 = this.e.b;
                h7Var.getClass();
                h7.a(str, str2);
                if (zBooleanValue) {
                    yf.a(this.b, mdVar.b);
                    g gVar = this.e;
                    PlaytimeParams playtimeParams = this.c;
                    gVar.getClass();
                    HashMap map = new HashMap();
                    map.put("ClickAppId", gVar.b);
                    c9 c9Var = new c9("campaign_s2s_click_no_playstore", d9.USER, map, new HashMap(), playtimeParams);
                    z4 z4Var = (z4) z3.G.getValue();
                    Context context2 = this.b;
                    z4Var.getClass();
                    context2.getClass();
                    z4Var.a(context2, c9Var, null);
                } else {
                    ((n7) z3.X.getValue()).a(mdVar.d, mdVar.b, new wd0(this, 29, this.c, this.b));
                }
            }
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{g.b0}, e);
        }
        PlaytimePartnerApp.ClickListener clickListener = this.d;
        if (clickListener != null) {
            clickListener.onFinished();
        }
        this.e.E.set(false);
    }

    @Override // io.adjoe.core.net.ed
    public final void onError(Exception exc) {
        u4 u4Var = new u4("s2s_tracking");
        u4Var.e = "Error executing Tracking link";
        String str = this.e.K;
        str.getClass();
        u4Var.b.put("s2sclickUrl", str);
        String str2 = this.e.q;
        str2.getClass();
        u4Var.b.put("creativeSetUUID", str2);
        u4Var.a();
        if (this.d != null) {
            String message = exc.getMessage();
            if ((exc instanceof d1 ? ((d1) exc).a : -1) != 400) {
                this.d.onError(exc);
            } else if (message == null || !message.equals("invalid campaign click request")) {
                this.d.onError(bb.m.b());
            } else {
                this.d.onError(bb.n.b());
            }
        }
        this.e.E.set(false);
    }
}
