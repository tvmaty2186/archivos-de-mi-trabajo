package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.os.Handler;
import android.view.MotionEvent;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.vungle.ads.AdConfig;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewError;
import com.vungle.ads.WebViewRenderProcessUnresponsive;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.k2;
import com.vungle.ads.internal.model.d1;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.q1;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.model.y1;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.p0;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.r1;
import defpackage.k6c;
import defpackage.oz;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class r implements com.vungle.ads.internal.ui.view.n, com.vungle.ads.internal.ui.view.o {
    public final com.vungle.ads.internal.ui.view.j a;
    public final i0 b;
    public final j3 c;
    public final com.vungle.ads.internal.ui.z d;
    public Executor e;
    public final com.vungle.ads.internal.omsdk.e f;
    public final com.vungle.ads.internal.platform.f g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2539h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f2540i;
    public boolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public Long m;
    public String n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public z s;
    public y t;
    public final Lazy u;
    public final Lazy v;
    public boolean w;
    public final Lazy x;
    public long y;
    public static final Set z = oz.Q(new String[]{"open", "openNonMraid", "openAppStore", "openPrivacy"});
    public static final Map A = kotlin.collections.b.h(new Pair("checkpoint.0", Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), new Pair("clickUrl", Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT));

    public r(com.vungle.ads.internal.ui.view.j jVar, i0 i0Var, j3 j3Var, com.vungle.ads.internal.ui.z zVar, com.vungle.ads.internal.executor.j jVar2, com.vungle.ads.internal.omsdk.e eVar, com.vungle.ads.internal.platform.f fVar) {
        jVar.getClass();
        i0Var.getClass();
        j3Var.getClass();
        zVar.getClass();
        jVar2.getClass();
        eVar.getClass();
        fVar.getClass();
        this.a = jVar;
        this.b = i0Var;
        this.c = j3Var;
        this.d = zVar;
        this.e = jVar2;
        this.f = eVar;
        this.g = fVar;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        Context context = jVar.getContext();
        context.getClass();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.o = kotlin.a.a(lazyThreadSafetyMode, new n(context));
        Context context2 = jVar.getContext();
        context2.getClass();
        this.p = kotlin.a.a(lazyThreadSafetyMode, new o(context2));
        Context context3 = jVar.getContext();
        context3.getClass();
        this.q = kotlin.a.a(lazyThreadSafetyMode, new p(context3));
        Context context4 = jVar.getContext();
        context4.getClass();
        this.r = kotlin.a.a(lazyThreadSafetyMode, new q(context4));
        this.u = kotlin.a.b(m.a);
        this.v = kotlin.a.b(new j(this));
        this.x = kotlin.a.b(new d(this));
    }

    public static final void d(r rVar) {
        rVar.getClass();
        String strB = rVar.c.b();
        List list = null;
        com.vungle.ads.internal.network.m mVarA = ((VungleApiClient) rVar.o.getValue()).a(new q1(list, rVar.m, rVar.b.e(), strB, rVar.n, (d1) null, 67));
        if (mVarA != null) {
            mVarA.a(new h(rVar));
            return;
        }
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("MRAIDPresenter", "Invalid ri call.");
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error RI API for placement: ");
        sbA.append(rVar.c.b());
        new NetworkUnreachable(sbA.toString()).setLogEntry$vungle_ads_release(rVar.b()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:267:0x063a  */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0228, code lost:
    
        r15 = r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x022c, code lost:
    
        r0 = com.vungle.ads.internal.util.r.a("url", r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0234, code lost:
    
        if (com.vungle.ads.internal.util.n.a(r0) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0236, code lost:
    
        new com.vungle.ads.InvalidCTAUrl(defpackage.ij6.h(')', "Invalid CTA Url (", r0)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0250, code lost:
    
        if (j() == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0252, code lost:
    
        r16.f2539h = 0;
        a("open", r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x025a, code lost:
    
        r16.f2539h = 0;
        r2 = r16.a.getContext();
        r2.getClass();
        r0 = com.vungle.ads.internal.util.l.a(r15, r0, r2, b(), new com.vungle.ads.internal.presenter.f(r15, r16));
        r2 = r16.f2540i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0276, code lost:
    
        if (r2 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0278, code lost:
    
        r2.a("open", "adClick", r16.c.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0281, code lost:
    
        if (r0 == false) goto L284;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0283, code lost:
    
        r0 = r16.f2540i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0285, code lost:
    
        if (r0 == null) goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0287, code lost:
    
        r0.a("open", "adLeftApplication", r16.c.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0208, code lost:
    
        if (r17.equals("open") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x021c, code lost:
    
        if (r17.equals("openNonMraid") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0220, code lost:
    
        r0 = r16.b.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0226, code lost:
    
        if (r0 == null) goto L101;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.lang.String r17, kotlinx.serialization.json.c r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1676
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.vungle.ads.internal.presenter.r.a(java.lang.String, kotlinx.serialization.json.c):void");
    }

    public final com.vungle.ads.internal.util.s b() {
        return (com.vungle.ads.internal.util.s) this.v.getValue();
    }

    public final com.vungle.ads.internal.network.r c() {
        return (com.vungle.ads.internal.network.r) this.r.getValue();
    }

    public final void e() {
        Boolean bool;
        a aVar = this.f2540i;
        if (aVar != null) {
            aVar.a("successfulView", null, this.c.a);
        }
        if (this.c.j()) {
            ConfigManager.INSTANCE.getClass();
            w2 w2Var = ConfigManager.a;
            if (!((w2Var == null || (bool = w2Var.f2527i) == null) ? false : bool.booleanValue()) || this.l.getAndSet(true)) {
                return;
            }
            this.e.execute(new k6c(this, 2));
        }
    }

    public final void f() {
        a((VungleError) new WebViewRenderProcessUnresponsive("fatal=true"), true, (String) null);
    }

    public final void g() {
        this.d.a();
    }

    /* JADX WARN: Code duplicated, block: B:77:0x014d  */
    public final void h() {
        int i2;
        String strQ;
        String strN;
        String strP;
        String strO;
        boolean z2;
        IndexHtmlError indexHtmlError;
        int b;
        this.k.set(false);
        AdConfig adConfigJ = this.b.j();
        if (adConfigJ != null && (b = adConfigJ.getB()) > 0) {
            this.w = (b & 2) == 2;
        }
        AdConfig adConfigJ2 = this.b.j();
        Integer numValueOf = adConfigJ2 != null ? Integer.valueOf(adConfigJ2.getAdOrientation()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            i2 = 7;
        } else {
            i2 = (numValueOf != null && numValueOf.intValue() == 1) ? 6 : 4;
        }
        this.a.setOrientation(i2);
        this.f.a();
        this.d.a((com.vungle.ads.internal.ui.view.n) this);
        this.d.a((com.vungle.ads.internal.ui.view.o) this);
        this.d.b(false);
        if (!this.b.H()) {
            String str = this.b.f2525i;
            File file = str != null ? new File(str) : null;
            if (file == null || !file.exists()) {
                Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Fail to load html ");
                sbA.append(file != null ? file.getPath() : null);
                indexHtmlError = new IndexHtmlError(reason, sbA.toString());
            } else {
                this.a.a(this.d, this.b.v());
                com.vungle.ads.internal.ui.view.j jVar = this.a;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("file://");
                sbA2.append(file.getPath());
                jVar.a(sbA2.toString());
                indexHtmlError = null;
            }
            if (indexHtmlError != null) {
                indexHtmlError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                a aVar = this.f2540i;
                if (aVar != null) {
                    aVar.a(indexHtmlError, this.c.a);
                }
                a();
                return;
            }
        }
        this.m = Long.valueOf(System.currentTimeMillis());
        z zVar = this.s;
        this.n = zVar != null ? ((r1) zVar).r() : null;
        z zVar2 = this.s;
        if (zVar2 == null || (strQ = ((r1) zVar2).q()) == null) {
            strQ = "";
        }
        z zVar3 = this.s;
        if (zVar3 == null || (strN = ((r1) zVar3).n()) == null) {
            strN = "";
        }
        z zVar4 = this.s;
        if (zVar4 == null || (strP = ((r1) zVar4).p()) == null) {
            strP = "";
        }
        z zVar5 = this.s;
        if (zVar5 == null || (strO = ((r1) zVar5).o()) == null) {
            strO = "";
        }
        this.b.a(strQ, strN, strP, strO);
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m()) {
            PrivacyManager.INSTANCE.getClass();
            if ("unknown".equals(PrivacyManager.b())) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        this.d.a(z2, ConfigManager.l(), ConfigManager.k(), ConfigManager.i(), ConfigManager.j());
        if (z2) {
            PrivacyManager.INSTANCE.getClass();
            PrivacyManager.a("opted_out_by_timeout", "vungle_modal", "");
        }
        int iA = this.b.a(Boolean.valueOf(this.c.j()));
        if (iA > 0) {
            ((com.vungle.ads.internal.util.o) this.u.getValue()).a(new k6c(this, 1), iA);
        } else {
            this.w = true;
        }
        a aVar2 = this.f2540i;
        if (aVar2 != null) {
            aVar2.a("start", null, this.c.b());
        }
    }

    public final void i() {
        Long l = this.m;
        if (l != null) {
            List listB = this.b.b("ad.close", String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((com.vungle.ads.internal.platform.c) this.g).k()));
            if (listB != null) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    com.vungle.ads.internal.network.p pVar = new com.vungle.ads.internal.network.p((String) it.next());
                    pVar.f2531i = "ad.close";
                    pVar.j = b();
                    c().a(pVar.a(), false);
                }
            }
        }
    }

    public final boolean j() {
        y1 y1Var;
        Long l;
        y1 y1Var2;
        Boolean bool;
        ConfigManager.INSTANCE.getClass();
        w2 w2Var = ConfigManager.a;
        if ((w2Var == null || (y1Var2 = w2Var.q) == null || (bool = y1Var2.a) == null) ? false : bool.booleanValue()) {
            return false;
        }
        if (this.f2539h == 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f2539h;
        w2 w2Var2 = ConfigManager.a;
        return jCurrentTimeMillis > ((w2Var2 == null || (y1Var = w2Var2.q) == null || (l = y1Var.b) == null) ? Long.MAX_VALUE : l.longValue());
    }

    public static final void c(r rVar) {
        rVar.getClass();
        rVar.i();
    }

    public static final void e(r rVar) {
        rVar.getClass();
        rVar.w = true;
    }

    public final void d() {
        if (this.w) {
            this.a.a("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    public final void a(a aVar) {
        this.f2540i = aVar;
    }

    public final void a(z zVar) {
        this.s = zVar;
    }

    public final void a(com.vungle.ads.internal.ui.k kVar) {
        this.t = kVar;
    }

    public final void a(int i2) {
        long j;
        AdSession adSession;
        a aVar;
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", "detach()");
        boolean z3 = (i2 & 1) != 0;
        boolean z4 = (i2 & 2) != 0;
        com.vungle.ads.internal.ui.z zVar = this.d;
        zVar.q = null;
        zVar.o = null;
        if (!z3 && z4 && !this.k.getAndSet(true) && (aVar = this.f2540i) != null) {
            aVar.a(TtmlNode.END, null, this.c.a);
        }
        com.vungle.ads.internal.omsdk.e eVar = this.f;
        if (!eVar.b || (adSession = eVar.c) == null) {
            j = 0;
        } else {
            adSession.finish();
            j = com.vungle.ads.internal.omsdk.e.d;
        }
        eVar.b = false;
        eVar.c = null;
        this.a.a(j);
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "user interaction");
            this.f2539h = System.currentTimeMillis();
            ((p0) this.x.getValue()).a(motionEvent);
        }
    }

    public final void a() {
        if (com.vungle.ads.internal.util.y.a()) {
            this.e.execute(new k6c(this, 0));
        } else {
            i();
        }
        com.vungle.ads.internal.util.y.a(new e(this));
    }

    public final void a(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new k(this));
        k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
        k2Var.c = 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        analyticsClient.a(k2Var, b(), str);
        analyticsClient.c(Sdk.SDKError.Reason.INLINE_INSTALL_ERROR, String.valueOf(str), b());
    }

    public final void a(String str, String str2) throws Throwable {
        str.getClass();
        str2.getClass();
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", new l(str, str2));
        if (z.contains(str)) {
            a(str, str2, false);
        }
    }

    public final void a(String str, String str2, boolean z2) throws Throwable {
        k2 k2Var = new k2(Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT);
        StringBuilder sb = new StringBuilder("command: ");
        sb.append(str);
        sb.append(", mainFrame: ");
        sb.append(z2);
        if (str2 != null) {
            sb.append(", url: ");
            sb.append(str2);
        }
        k2Var.a(sb.toString());
        AnalyticsClient.a(AnalyticsClient.INSTANCE, k2Var, b(), 4);
    }

    public final void a(boolean z2, String str) {
        str.getClass();
        if (z2) {
            WebViewError webViewError = new WebViewError(str);
            webViewError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
            a aVar = this.f2540i;
            if (aVar != null) {
                aVar.a(webViewError, this.c.a);
            }
            a();
        }
    }

    public final void a(VungleError vungleError, boolean z2, String str) {
        boolean z3 = com.vungle.ads.internal.util.u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("handleWebViewException: ");
        sbA.append(vungleError.getLocalizedMessage());
        sbA.append(", fatal: ");
        sbA.append(z2);
        sbA.append(", errorMsg: ");
        sbA.append(str);
        com.vungle.ads.internal.util.t.b("MRAIDPresenter", sbA.toString());
        vungleError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
        if (z2) {
            a aVar = this.f2540i;
            if (aVar != null) {
                aVar.a(vungleError, this.c.a);
            }
            a();
        }
    }
}
