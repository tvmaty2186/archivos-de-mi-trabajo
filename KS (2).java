package com.facebook.ads.redexgen.X;

import android.webkit.WebView;
import com.facebook.ads.AdError;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class KS implements InterfaceC2147kr {
    public final C1827fb A00;
    public final InterfaceC1846fu A01;
    public final C2155kz A02;
    public final C1027Hi A03;
    public final boolean A04;

    public KS(C1027Hi c1027Hi, InterfaceC1846fu interfaceC1846fu, C2155kz c2155kz, C1827fb c1827fb, boolean z) {
        this.A03 = c1027Hi;
        this.A01 = interfaceC1846fu;
        this.A02 = c2155kz;
        this.A00 = c1827fb;
        this.A04 = z;
    }

    private final void A00() {
        WebView webView = new WebView(this.A03);
        webView.getSettings().setCacheMode(1);
        C1847fv playableWebViewClient = new C1847fv(this.A00, this.A01, this.A04);
        webView.setWebViewClient(playableWebViewClient);
        webView.loadUrl(this.A00.A0M());
        playableWebViewClient.A03();
    }

    private void A01(boolean z) {
        if (this.A00.A0G() == EnumC1828fc.A05) {
            A00();
            return;
        }
        String strA0M = this.A00.A0M();
        if (z) {
            C2155kz c2155kz = this.A02;
            String markupUrlResult = this.A00.A0M();
            strA0M = c2155kz.A0S(markupUrlResult);
        }
        this.A00.A0U(strA0M);
        this.A01.AGL();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2147kr
    public final void AEJ() {
        if (this.A04) {
            this.A01.AGK(AdError.CACHE_ERROR);
        } else {
            A01(false);
        }
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2147kr
    public final void AEU() {
        A01(true);
    }
}
