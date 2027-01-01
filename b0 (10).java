package com.tapjoy;

import com.tapjoy.internal.f2;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b0 implements TJOfferwallDiscoverRequestListener {
    public final /* synthetic */ TJOfferwallDiscoverView a;

    public b0(TJOfferwallDiscoverView tJOfferwallDiscoverView) {
        this.a = tJOfferwallDiscoverView;
    }

    @Override // com.tapjoy.TJOfferwallDiscoverRequestListener
    public final void onContentRequestFailure(TJError tJError) {
        TJOfferwallDiscoverListener tJOfferwallDiscoverListener = this.a.c;
        if (tJOfferwallDiscoverListener != null) {
            tJOfferwallDiscoverListener.requestFailure(tJError);
        }
        this.a.clearContent();
    }

    @Override // com.tapjoy.TJOfferwallDiscoverRequestListener
    public final void onContentRequestSuccess(f2 f2Var) {
        TJOfferwallDiscoverView tJOfferwallDiscoverView = this.a;
        tJOfferwallDiscoverView.d = f2Var;
        TJWebView tJWebView = tJOfferwallDiscoverView.a;
        if (tJWebView == null) {
            TapjoyLog.d("Webview is null");
            return;
        }
        String placementURL = TapjoyConnectCore.getInstance().getPlacementURL();
        String str = f2Var.b;
        if (str == null) {
            str = "";
        }
        tJWebView.loadDataWithBaseURL(placementURL, str, "text/html", "charset=UTF-8", null);
    }
}
