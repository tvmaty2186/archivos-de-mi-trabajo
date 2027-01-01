package io.adjoe.sdk.internal;

import android.content.Context;
import android.widget.FrameLayout;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import defpackage.dv9;
import defpackage.qub;
import defpackage.ts2;
import io.adjoe.core.net.Cif;
import io.adjoe.core.net.bd;
import io.adjoe.core.net.c1;
import io.adjoe.core.net.c9;
import io.adjoe.core.net.d9;
import io.adjoe.core.net.e7;
import io.adjoe.core.net.f7;
import io.adjoe.core.net.fe;
import io.adjoe.core.net.g7;
import io.adjoe.core.net.g9;
import io.adjoe.core.net.q5;
import io.adjoe.core.net.r1;
import io.adjoe.core.net.r5;
import io.adjoe.core.net.u1;
import io.adjoe.core.net.u4;
import io.adjoe.core.net.v1;
import io.adjoe.core.net.x4;
import io.adjoe.core.net.z3;
import io.adjoe.core.net.z4;
import io.adjoe.executor.JoExecutorScope;
import io.adjoe.logger.JoeLogger;
import io.adjoe.logger.LogTag;
import io.adjoe.sdk.PlaytimeParams;
import io.adjoe.sdk.custom.AppDetails;
import io.adjoe.sdk.custom.CampaignEngagementType;
import io.adjoe.sdk.custom.PlaytimeAdvancePlusConfig;
import io.adjoe.sdk.custom.PlaytimeStreakInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    public static final LogTag b0 = f7.a;
    public static final ArrayList c0 = new ArrayList();
    public final int A;
    public final int B;
    public final AppDetails C;
    public final AtomicBoolean D;
    public final AtomicBoolean E;
    public final AtomicBoolean F;
    public final AtomicBoolean G;
    public final int H;
    public final float I;
    public final String J;
    public String K;
    public String L;
    public String M;
    public PlaytimePromoEvent N;
    public int O;
    public int P;
    public int Q;
    public String R;
    public String S;
    public PlaytimeAdvancePlusConfig T;
    public boolean U;
    public int V;
    public PlaytimeStreakInfo W;
    public final int X;
    public final boolean Y;
    public final PlaytimePartnerApp.Promotion Z;
    public final long a;
    public String a0;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f3098h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Date f3099i;
    public final Date j;
    public final Date k;
    public final Date l;
    public final List m;
    public final x4 n;
    public final boolean o;
    public final String p;
    public final String q;
    public final boolean r;
    public final Date s;
    public final double t;
    public final String u;
    public final String v;
    public final String w;
    public final String x;
    public final int y;
    public final int z;

    public g(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Date date, Date date2, Date date3, Date date4, int i2, List list, x4 x4Var, PlaytimePartnerApp.Promotion promotion, boolean z, String str9, String str10, boolean z2, Date date5, double d, String str11, String str12, String str13, int i3, int i4, int i5, int i6, int i7, float f, String str14, boolean z3, AppDetails appDetails) {
        LogTag logTag = o.a;
        this.a = System.currentTimeMillis();
        this.D = new AtomicBoolean(false);
        this.E = new AtomicBoolean(false);
        this.F = new AtomicBoolean(false);
        this.G = new AtomicBoolean(false);
        this.c = str;
        this.b = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.f3098h = str7;
        this.x = str8;
        this.f3099i = date;
        this.j = date2;
        this.k = date3;
        this.l = date4;
        this.m = Collections.unmodifiableList(list);
        this.n = x4Var;
        this.Z = promotion;
        this.o = z;
        this.p = str9;
        this.q = str10;
        this.r = z2;
        this.s = date5;
        this.t = d;
        this.u = str11;
        this.v = str12;
        this.w = str13;
        this.y = i3;
        this.z = i4;
        this.A = i5;
        this.B = i6;
        this.H = i7;
        this.I = f;
        this.J = str14;
        this.C = appDetails;
        this.X = i2;
        this.Y = z3;
    }

    public final void a(Context context, PlaytimeParams playtimeParams, PlaytimePartnerApp.ViewListener viewListener) {
        try {
            l.a(context, this.L, this.q, o.a(System.currentTimeMillis()), new r5(o.q(context) ? q5.ADVANCED : q5.STUDIO), viewListener);
            this.D.set(true);
            HashMap map = new HashMap();
            map.put("ViewAppId", this.b);
            c9 c9Var = new c9("campaign_s2s_view", d9.USER, new HashMap(), map, playtimeParams);
            z4 z4Var = (z4) z3.G.getValue();
            z4Var.getClass();
            context.getClass();
            z4Var.a(context, c9Var, null);
        } catch (Exception e) {
            JoeLogger.Log logWarn = ((JoeLogger) e7.a.getValue()).warn("Unable to execute s2s View");
            logWarn.withTag(b0);
            logWarn.withError(e);
            logWarn.log();
            u4 u4Var = new u4("s2s_tracking");
            u4Var.e = "Error executing Tracking link";
            String str = this.L;
            str.getClass();
            u4Var.b.put("s2sViewUrl", str);
            String str2 = this.q;
            str2.getClass();
            u4Var.b.put("creativeSetUUID", str2);
            u4Var.f = e;
            u4Var.a();
            if (viewListener != null) {
                viewListener.onError();
            }
            this.F.set(false);
        }
    }

    public void executeClick(Context context, FrameLayout frameLayout, PlaytimeParams playtimeParams, PlaytimePartnerApp.ClickListener clickListener) {
        g gVar;
        PlaytimePartnerApp.ClickListener clickListener2;
        Exception exc;
        Context contextX = o.x(context);
        if (contextX == null) {
            Exception exc2 = new Exception("Could not execute click for \" + packageName + \" because the context is null.");
            JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info(exc2.getMessage());
            logInfo.withTag(f7.a);
            logInfo.log();
            if (clickListener != null) {
                clickListener.onError(exc2);
                return;
            }
            return;
        }
        if (!bd.a()) {
            Exception exc3 = new Exception(dv9.l(new StringBuilder("Could not execute click for "), this.b, " because API was not called on the main process"));
            JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info(exc3.getMessage());
            logInfo2.withTag(f7.a);
            logInfo2.log();
            if (clickListener != null) {
                clickListener.onError(exc3);
                return;
            }
            return;
        }
        if (this.a + 1200000 < System.currentTimeMillis()) {
            Exception exc4 = new Exception(dv9.l(new StringBuilder("Could not execute click for "), this.b, " because the campaign list is stale."));
            JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info(exc4.getMessage());
            logInfo3.withTag(f7.a);
            logInfo3.log();
            if (clickListener != null) {
                clickListener.onError(exc4);
                return;
            }
            return;
        }
        try {
            try {
                if (this.E.getAndSet(true)) {
                    if (clickListener != null) {
                        clickListener.onAlreadyClicking();
                        return;
                    }
                    JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("Click is still being executed");
                    logInfo4.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                    logInfo4.withTag(f7.a);
                    logInfo4.log();
                    return;
                }
                LinkedHashSet linkedHashSet = v1.a;
                ((JoExecutorScope) g9.a.getValue()).cpu(new u1(new r1(this.b)));
                if (!Cif.a(this.K)) {
                    a(contextX, playtimeParams, CampaignEngagementType.Click.INSTANCE, clickListener);
                    return;
                }
                if (frameLayout == null) {
                    if (clickListener != null) {
                        clickListener.onError(null);
                    } else {
                        JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("Cannot execute click because the container is null");
                        logInfo5.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                        logInfo5.withTag(f7.a);
                        logInfo5.log();
                    }
                    this.E.set(false);
                    return;
                }
                JoeLogger.Log logInfo6 = ((JoeLogger) e7.a.getValue()).info("Executing click");
                logInfo6.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                logInfo6.withTag(f7.a);
                logInfo6.log();
                HashMap map = new HashMap();
                map.put("ClickAppId", this.b);
                c9 c9Var = new c9("install_clicked", d9.USER, new HashMap(), map, playtimeParams);
                z4 z4Var = (z4) z3.G.getValue();
                z4Var.getClass();
                z4Var.a(contextX, c9Var, null);
                gVar = this;
                clickListener2 = clickListener;
                try {
                    g9.a(new ts2(gVar, z3.b(), contextX, frameLayout, clickListener2, 6));
                    return;
                } catch (Exception e) {
                    e = e;
                }
            } catch (Exception e2) {
                exc = e2;
                gVar = this;
                clickListener2 = clickListener;
            }
        } catch (Exception e3) {
            e = e3;
            gVar = this;
            clickListener2 = clickListener;
        }
        exc = e;
        Lazy lazy = e7.a;
        JoeLogger.Log logWarn = ((JoeLogger) lazy.getValue()).warn("Unexpected error");
        logWarn.withTag(b0);
        logWarn.withError(exc);
        logWarn.log();
        Exception exc5 = new Exception(dv9.l(new StringBuilder("An error occurred while executing click for "), gVar.b, " (5)."));
        JoeLogger.Log logInfo7 = ((JoeLogger) lazy.getValue()).info(exc5.getMessage());
        logInfo7.withTag(f7.a);
        logInfo7.log();
        if (clickListener2 != null) {
            clickListener2.onError(exc5);
        }
        gVar.E.set(false);
    }

    public void executeView(Context context, FrameLayout frameLayout, PlaytimeParams playtimeParams, PlaytimePartnerApp.ViewListener viewListener) {
        Exception exc;
        PlaytimePartnerApp.ViewListener viewListener2;
        Context contextX = o.x(context);
        try {
            if (contextX == null) {
                JoeLogger.Log logInfo = ((JoeLogger) e7.a.getValue()).info("Could not execute view because the context is null");
                logInfo.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                logInfo.withTag(f7.a);
                logInfo.log();
                if (viewListener != null) {
                    viewListener.onError();
                    return;
                }
                return;
            }
            try {
                if (!bd.a()) {
                    JoeLogger.Log logInfo2 = ((JoeLogger) e7.a.getValue()).info("Could not execute view because API was not called on the main process");
                    logInfo2.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                    logInfo2.withTag(f7.a);
                    logInfo2.log();
                    if (viewListener != null) {
                        viewListener.onError();
                        return;
                    }
                    return;
                }
                if (this.a + 1200000 < System.currentTimeMillis()) {
                    JoeLogger.Log logInfo3 = ((JoeLogger) e7.a.getValue()).info("Could not execute view because the campaign list is stale");
                    logInfo3.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                    logInfo3.withTag(f7.a);
                    logInfo3.log();
                    if (viewListener != null) {
                        viewListener.onError();
                        return;
                    }
                    return;
                }
                if (this.D.get()) {
                    JoeLogger.Log logInfo4 = ((JoeLogger) e7.a.getValue()).info("App has already been viewed");
                    logInfo4.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                    logInfo4.withTag(f7.a);
                    logInfo4.log();
                    if (viewListener != null) {
                        viewListener.onFinished();
                        return;
                    }
                    return;
                }
                if (this.F.getAndSet(true)) {
                    JoeLogger.Log logInfo5 = ((JoeLogger) e7.a.getValue()).info("View is already being executed");
                    logInfo5.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                    logInfo5.withTag(f7.a);
                    logInfo5.log();
                    if (viewListener != null) {
                        viewListener.onAlreadyViewing();
                        return;
                    }
                    return;
                }
                try {
                    if (this.D.get() || this.f3099i != null) {
                        this.F.set(false);
                        JoeLogger.Log logInfo6 = ((JoeLogger) e7.a.getValue()).info("App has already been viewed");
                        logInfo6.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                        logInfo6.withTag(f7.a);
                        logInfo6.log();
                        if (viewListener != null) {
                            viewListener.onFinished();
                            return;
                        }
                        return;
                    }
                    Lazy lazy = e7.a;
                    JoeLogger.Log logInfo7 = ((JoeLogger) lazy.getValue()).info("Executing view");
                    logInfo7.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                    LogTag logTag = f7.a;
                    logInfo7.withTag(logTag);
                    logInfo7.log();
                    if (!Cif.a(this.L)) {
                        a(contextX, playtimeParams, viewListener);
                        return;
                    }
                    if (frameLayout == null) {
                        JoeLogger.Log logInfo8 = ((JoeLogger) lazy.getValue()).info("Cannot execute view because the container is null");
                        logInfo8.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
                        logInfo8.withTag(logTag);
                        logInfo8.log();
                        if (viewListener != null) {
                            viewListener.onError();
                            return;
                        }
                        return;
                    }
                    viewListener2 = viewListener;
                    try {
                        g9.a(new ts2(this, playtimeParams, contextX, frameLayout, viewListener2, 7));
                        return;
                    } catch (Exception e) {
                        e = e;
                        this = this;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (Exception e3) {
                e = e3;
                viewListener2 = viewListener;
            }
            exc = e;
            Lazy lazy2 = e7.a;
            JoeLogger.Log logWarn = ((JoeLogger) lazy2.getValue()).warn("Unexpected error");
            logWarn.withTag(b0);
            logWarn.withError(exc);
            logWarn.log();
            JoeLogger.Log logInfo9 = ((JoeLogger) lazy2.getValue()).info("An error occurred while executing the view (4)");
            logInfo9.withData(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.b);
            logInfo9.withTag(f7.a);
            logInfo9.log();
            if (viewListener2 != null) {
                viewListener2.onError();
            }
            this.F.set(false);
        } catch (Exception e4) {
            exc = e4;
            viewListener2 = viewListener;
        }
    }

    public abstract String getPackageName();

    public final Unit a(c1 c1Var, Context context, FrameLayout frameLayout, PlaytimePartnerApp.ClickListener clickListener) {
        g gVar;
        try {
            gVar = this;
            try {
                c1Var.a(context, gVar, CampaignEngagementType.Click.INSTANCE, new r5(q5.ADVANCED), new b(this, context, frameLayout, clickListener));
            } catch (Exception e) {
                e = e;
                qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{b0}, e);
                if (clickListener != null) {
                    clickListener.onError(null);
                }
                gVar.E.set(false);
            }
        } catch (Exception e2) {
            e = e2;
            gVar = this;
        }
        return null;
    }

    public final void a(Context context, PlaytimeParams playtimeParams, CampaignEngagementType campaignEngagementType, PlaytimePartnerApp.ClickListener clickListener) {
        q5 q5Var;
        try {
            if (o.q(context)) {
                q5Var = q5.ADVANCED;
            } else {
                q5Var = q5.STUDIO;
            }
            l.a(context, campaignEngagementType.appendToUrl(this.K), this.q, o.a(System.currentTimeMillis()), new r5(q5Var), new f(this, campaignEngagementType, context, playtimeParams, clickListener));
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unable to execute s2s click"), new LogTag[]{b0}, e);
            if (clickListener != null) {
                clickListener.onError(e);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0067  */
    public final Unit a(PlaytimeParams playtimeParams, Context context, FrameLayout frameLayout, PlaytimePartnerApp.ViewListener viewListener) {
        Context context2;
        g7 g7VarC;
        try {
            c1 c1VarB = z3.b();
            HashMap map = new HashMap();
            map.put("ViewAppId", this.b);
            ((z4) z3.G.getValue()).a(context, new c9("campaign_view", d9.USER, new HashMap(), map, playtimeParams));
            if (this.o) {
                ArrayList arrayList = c0;
                if (arrayList.contains(this.b) || (g7VarC = fe.b.a(context).c(this.b)) == null) {
                    context2 = context;
                } else {
                    context2 = context;
                    z3.b().a(context2, g7VarC.j, g7VarC.f3051h, new r5(q5.ADVANCED), new d(this, frameLayout));
                    arrayList.add(this.b);
                }
            } else {
                context2 = context;
            }
            c1VarB.a(context2, this.b, new r5(q5.ADVANCED), new e(this, context2, viewListener, frameLayout));
            return null;
        } catch (Exception e) {
            qub.r(((JoeLogger) e7.a.getValue()).warn("Unexpected error"), new LogTag[]{b0}, e);
            if (viewListener != null) {
                viewListener.onError();
            }
            this.F.set(false);
            return null;
        }
    }
}
