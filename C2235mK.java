package com.facebook.ads.redexgen.X;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.mK, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C2235mK extends WebViewClient {
    public final /* synthetic */ CallableC2236mL A00;

    public C2235mK(CallableC2236mL callableC2236mL) {
        this.A00 = callableC2236mL;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        AbstractC2676tX.A0D(AbstractC2195lf.A2j);
        return true;
    }
}
