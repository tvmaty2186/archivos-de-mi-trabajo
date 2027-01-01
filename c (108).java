package com.tapjoy;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class c implements Runnable {
    public final /* synthetic */ Context a;
    public final /* synthetic */ TJPlacementData b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ TJAdUnit d;

    public c(TJAdUnit tJAdUnit, Context context, TJPlacementData tJPlacementData, boolean z) {
        this.d = tJAdUnit;
        this.a = context;
        this.b = tJPlacementData;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        TJAdUnit tJAdUnit = this.d;
        Context context = this.a;
        if (Looper.myLooper() != Looper.getMainLooper() || tJAdUnit.f2452i || context == null) {
            z = tJAdUnit.f2452i;
        } else {
            TapjoyLog.d("Constructing ad unit");
            tJAdUnit.f2452i = true;
            try {
                tJAdUnit.d = new View(context);
                TJWebView tJWebView = new TJWebView(context);
                tJAdUnit.e = tJWebView;
                tJWebView.setWebViewClient(tJAdUnit.l);
                tJAdUnit.e.setWebChromeClient(tJAdUnit.m);
                tJAdUnit.c = new TJAdUnitJSBridge(new k(tJAdUnit));
                if (context instanceof TJAdUnitActivity) {
                    tJAdUnit.setAdUnitActivity((TJAdUnitActivity) context);
                }
                z = tJAdUnit.f2452i;
            } catch (Exception e) {
                TapjoyLog.w(e.getMessage());
                z = false;
            }
        }
        if (z) {
            TapjoyLog.i("Loading ad unit content");
            this.d.g = true;
            try {
                boolean zIsEmpty = TextUtils.isEmpty(this.b.getRedirectURL());
                TJPlacementData tJPlacementData = this.b;
                if (!zIsEmpty) {
                    boolean zIsPreloadDisabled = tJPlacementData.isPreloadDisabled();
                    TJAdUnit tJAdUnit2 = this.d;
                    if (zIsPreloadDisabled) {
                        tJAdUnit2.e.postUrl(this.b.getRedirectURL(), null);
                    } else {
                        tJAdUnit2.e.loadUrl(this.b.getRedirectURL());
                    }
                } else if (tJPlacementData.getBaseURL() == null || this.b.getHttpResponse() == null) {
                    TapjoyLog.e("Error loading ad unit content");
                    this.d.g = false;
                } else {
                    this.d.e.loadDataWithBaseURL(this.b.getBaseURL(), this.b.getHttpResponse(), "text/html", "utf-8", null);
                }
            } catch (Exception unused) {
                TapjoyLog.e("Error loading ad unit content");
                this.d.g = false;
            }
            TJAdUnit tJAdUnit3 = this.d;
            tJAdUnit3.f2451h = tJAdUnit3.g && this.c;
        }
    }
}
