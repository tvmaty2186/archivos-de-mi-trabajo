package com.applovin.impl.adview;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.webkit.WebSettings;
import com.applovin.impl.c5;
import com.applovin.impl.d8;
import com.applovin.impl.j2;
import com.applovin.impl.l0;
import com.applovin.impl.p0;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.t8;
import com.applovin.impl.u7;
import com.applovin.impl.v7;
import com.applovin.impl.y4;
import com.applovin.impl.y7;
import defpackage.ii1;
import defpackage.n89;
import defpackage.qub;
import defpackage.zg0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class b extends l0 {
    private static final Set j = Collections.newSetFromMap(new WeakHashMap());
    private static final Object k = new Object();
    private final com.applovin.impl.sdk.p c;
    private final com.applovin.impl.sdk.l d;
    private com.applovin.impl.sdk.ad.b e;
    private boolean f;
    private boolean g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f523h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Object f524i;

    /* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
    public class a extends y4 {
        public a() {
        }

        @Override // com.applovin.impl.y4
        public Map a() {
            return CollectionUtils.hashMap("name", "AdWebView");
        }
    }

    public b(c cVar, com.applovin.impl.sdk.l lVar, Context context) {
        super(context);
        this.f523h = new ArrayList();
        this.f524i = new Object();
        if (lVar == null) {
            zg0.p("No sdk specified.");
            throw null;
        }
        this.d = lVar;
        this.c = lVar.Q();
        Integer num = (Integer) lVar.a(c5.R6);
        if (num.intValue() > 0) {
            synchronized (k) {
                Set set = j;
                set.add(this);
                u7.a("AdWebView", set.size(), num.intValue(), lVar.E());
            }
        }
        setBackgroundColor(0);
        WebSettings settings = getSettings();
        settings.setSupportMultipleWindows(false);
        int i2 = 1;
        settings.setJavaScriptEnabled(true);
        setWebViewClient(cVar != null ? cVar : new a());
        setWebChromeClient(new com.applovin.impl.t(cVar != null ? cVar.d() : null, lVar));
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        setScrollBarStyle(33554432);
        if (p0.f() && ((Boolean) lVar.a(c5.m6)).booleanValue()) {
            setWebViewRenderProcessClient(new d(lVar).a());
        }
        setOnTouchListener(new n89(i2));
        setOnLongClickListener(new ii1(this, i2));
    }

    private void b() {
        synchronized (this.f524i) {
            try {
                Iterator it = this.f523h.iterator();
                while (it.hasNext()) {
                    t8.a(this, (String) it.next(), "AdWebView", this.d);
                }
                this.f523h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(com.applovin.impl.sdk.ad.b bVar) {
        if (this.f) {
            com.applovin.impl.sdk.p.h("AdWebView", "Ad can not be loaded in a destroyed webview");
            return;
        }
        this.e = bVar;
        try {
            applySettings(bVar);
            if (u7.a(bVar.getSize())) {
                setVisibility(0);
            }
            bVar.a(SystemClock.elapsedRealtime());
            if (bVar instanceof com.applovin.impl.sdk.ad.a) {
                loadDataWithBaseURL(bVar.l(), ((com.applovin.impl.sdk.ad.a) bVar).h1(), "text/html", null, "");
                if (com.applovin.impl.sdk.p.a()) {
                    this.c.a("AdWebView", "AppLovinAd rendered");
                    return;
                }
                return;
            }
            if (bVar instanceof v7) {
                v7 v7Var = (v7) bVar;
                y7 y7VarG1 = v7Var.g1();
                if (y7VarG1 == null) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a("AdWebView", "No companion ad provided.");
                        return;
                    }
                    return;
                }
                d8 d8VarE = y7VarG1.e();
                Uri uriC = d8VarE.c();
                String string = uriC != null ? uriC.toString() : "";
                String strB = d8VarE.b();
                String strI1 = v7Var.i1();
                if (!StringUtils.isValidString(string) && !StringUtils.isValidString(strB)) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.b("AdWebView", "Unable to load companion ad. No resources provided.");
                        return;
                    }
                    return;
                }
                if (d8VarE.d() == d8.a.STATIC) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a("AdWebView", "Rendering WebView for static VAST ad");
                    }
                    String strA = a((String) this.d.a(c5.a5), string);
                    if (v7Var.x1() && v7Var.isOpenMeasurementEnabled() && v7Var.y1()) {
                        strA = this.d.g0().a(strA, j2.a((AppLovinAdImpl) bVar));
                    }
                    loadDataWithBaseURL(bVar.l(), strA, "text/html", null, "");
                    return;
                }
                if (d8VarE.d() == d8.a.HTML) {
                    if (!StringUtils.isValidString(strB)) {
                        if (StringUtils.isValidString(string)) {
                            if (com.applovin.impl.sdk.p.a()) {
                                this.c.a("AdWebView", "Preparing to load HTML VAST ad resourceUri");
                            }
                            a(string, bVar.l(), strI1, this.d, v7Var);
                            return;
                        }
                        return;
                    }
                    String strA2 = a(strI1, strB);
                    if (StringUtils.isValidString(strA2)) {
                        strB = strA2;
                    }
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a("AdWebView", "Rendering WebView for HTML VAST ad with resourceContents: " + strB);
                    }
                    loadDataWithBaseURL(bVar.l(), strB, "text/html", null, "");
                    return;
                }
                String str = string;
                if (d8VarE.d() != d8.a.IFRAME) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.b("AdWebView", "Failed to render VAST companion ad of invalid type");
                        return;
                    }
                    return;
                }
                if (StringUtils.isValidString(str)) {
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a("AdWebView", "Preparing to load iFrame VAST ad resourceUri");
                    }
                    a(str, bVar.l(), strI1, this.d, v7Var);
                } else if (StringUtils.isValidString(strB)) {
                    String strA3 = a(strI1, strB);
                    if (StringUtils.isValidString(strA3)) {
                        strB = strA3;
                    }
                    if (com.applovin.impl.sdk.p.a()) {
                        this.c.a("AdWebView", "Rendering WebView for iFrame VAST ad with resourceContents: " + strB);
                    }
                    loadDataWithBaseURL(bVar.l(), strB, "text/html", null, "");
                }
            }
        } catch (Throwable th) {
            throw new RuntimeException("Unable to render AppLovin ad (" + (bVar != null ? String.valueOf(bVar.getAdIdNumber()) : "null") + ") - " + th);
        }
    }

    @Override // android.webkit.WebView
    public void destroy() {
        this.f = true;
        this.g = false;
        super.destroy();
    }

    public com.applovin.impl.sdk.ad.b getCurrentAd() {
        return this.e;
    }

    public void setAdHtmlLoaded(boolean z) {
        this.g = z;
        if (z && ((Boolean) this.d.a(c5.J6)).booleanValue()) {
            b();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
    }

    @Override // android.view.View
    public void scrollTo(int i2, int i3) {
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i2, int i3, int i4, int i5) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(View view) {
        if (!com.applovin.impl.sdk.p.a()) {
            return true;
        }
        this.c.a("AdWebView", "Received a LongClick event.");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean a(View view, MotionEvent motionEvent) {
        if (view.hasFocus()) {
            return false;
        }
        view.requestFocus();
        return false;
    }

    public void a(String str) {
        if (((Boolean) this.d.a(c5.J6)).booleanValue()) {
            if (this.g) {
                t8.a(this, str, "AdWebView", this.d);
                return;
            }
            synchronized (this.f523h) {
                this.f523h.add(str);
            }
            return;
        }
        t8.a(this, str, "AdWebView", this.d);
    }

    private void a(String str, String str2, String str3, com.applovin.impl.sdk.l lVar, v7 v7Var) {
        String strA = a(str3, str);
        if (StringUtils.isValidString(strA)) {
            if (com.applovin.impl.sdk.p.a()) {
                qub.u("Rendering webview for VAST ad with resourceContents : ", strA, this.c, "AdWebView");
            }
            loadDataWithBaseURL(str2, strA, "text/html", null, "");
            return;
        }
        String strA2 = a((String) lVar.a(c5.b5), str);
        if (StringUtils.isValidString(strA2)) {
            if (v7Var.x1() && v7Var.isOpenMeasurementEnabled()) {
                strA2 = lVar.g0().a(strA2, j2.a((AppLovinAdImpl) v7Var));
            }
            if (com.applovin.impl.sdk.p.a()) {
                qub.u("Rendering webview for VAST ad with resourceContents : ", strA2, this.c, "AdWebView");
            }
            loadDataWithBaseURL(str2, strA2, "text/html", null, "");
            return;
        }
        if (com.applovin.impl.sdk.p.a()) {
            qub.u("Rendering webview for VAST ad with resourceURL : ", str, this.c, "AdWebView");
        }
        loadUrl(str);
    }

    private String a(String str, String str2) {
        if (StringUtils.isValidString(str)) {
            return str.replace("{SOURCE}", str2);
        }
        return null;
    }
}
