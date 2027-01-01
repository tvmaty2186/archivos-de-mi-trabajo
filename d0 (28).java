package com.vungle.ads.internal.presenter;

import android.content.Context;
import android.webkit.WebView;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.px8;
import defpackage.y02;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class d0 extends Lambda implements Function0 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ i0 b;
    public final /* synthetic */ j3 c;
    public final /* synthetic */ com.vungle.ads.internal.load.f d;
    public final /* synthetic */ Long e;
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.vungle.ads.internal.model.f0 f2538h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, i0 i0Var, j3 j3Var, com.vungle.ads.internal.load.f fVar, Long l, String str, String str2, com.vungle.ads.internal.model.f0 f0Var) {
        super(0);
        this.a = context;
        this.b = i0Var;
        this.c = j3Var;
        this.d = fVar;
        this.e = l;
        this.f = str;
        this.g = str2;
        this.f2538h = f0Var;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0073  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        Object objH;
        boolean z;
        ReentrantLock reentrantLock = f0.a;
        Context context = this.a;
        i0 i0Var = this.b;
        j3 j3Var = this.c;
        com.vungle.ads.internal.load.f fVar = this.d;
        Long l = this.e;
        String str = this.f;
        String str2 = this.g;
        com.vungle.ads.internal.model.f0 f0Var = this.f2538h;
        try {
            px8 px8Var = Result.Companion;
            WebView webView = new WebView(context.getApplicationContext());
            com.vungle.ads.internal.platform.g.a(webView, f0Var);
            LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
            com.vungle.ads.internal.ui.z zVar = new com.vungle.ads.internal.ui.z(i0Var, j3Var, ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) kotlin.a.a(lazyThreadSafetyMode, new b0(context)).getValue())).f(), (com.vungle.ads.internal.platform.f) kotlin.a.a(lazyThreadSafetyMode, new c0(context)).getValue(), fVar, l);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.m()) {
                PrivacyManager.INSTANCE.getClass();
                if ("unknown".equals(PrivacyManager.b())) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            zVar.a(z, ConfigManager.l(), ConfigManager.k(), ConfigManager.i(), ConfigManager.j());
            webView.setWebViewClient(zVar);
            webView.loadUrl(str);
            f0.b.put(String.valueOf(str2), new a0(zVar, webView));
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.CONCURRENT_CACHED_WEBVIEW_COUNT, f0.b.size(), i0Var.q(), null, 8);
            boolean z2 = com.vungle.ads.internal.util.u.a;
            objH = Result.m806constructorimpl(Integer.valueOf(com.vungle.ads.internal.util.t.a("WebViewManager", "Preload complete. Cache size: " + f0.b.size())));
        } catch (Throwable th) {
            px8 px8Var2 = Result.Companion;
            objH = y02.h(th);
        }
        com.vungle.ads.internal.load.f fVar2 = this.d;
        Throwable thM809exceptionOrNullimpl = Result.m809exceptionOrNullimpl(objH);
        if (thM809exceptionOrNullimpl != null) {
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("WebViewManager", "Preload webview failed", thM809exceptionOrNullimpl);
            fVar2.b();
        }
        return Unit.a;
    }
}
