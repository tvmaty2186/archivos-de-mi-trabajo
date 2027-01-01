package defpackage;

import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ixb implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebView b;

    public /* synthetic */ ixb(WebView webView, int i2) {
        this.a = i2;
        this.b = webView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i2 = this.a;
        WebView webView = this.b;
        switch (i2) {
            case 0:
                webView.setVisibility(0);
                break;
            default:
                webView.destroy();
                break;
        }
    }
}
