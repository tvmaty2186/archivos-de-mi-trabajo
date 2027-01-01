package defpackage;

import android.webkit.WebView;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.MyWebViewClient;
import com.newleaf.app.android.victor.config.WebPageConfig;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
public final /* synthetic */ class smb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebActivity b;

    public /* synthetic */ smb(WebActivity webActivity, int i2) {
        this.a = i2;
        this.b = webActivity;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        String pageUrl;
        Unit unit;
        int i2 = this.a;
        WebActivity webActivity = this.b;
        switch (i2) {
            case 0:
                int i3 = WebActivity.R;
                return new MyWebViewClient(webActivity.P);
            case 1:
                int i4 = WebActivity.R;
                return new xw5(webActivity);
            case 2:
                int i5 = WebActivity.R;
                webActivity.K();
                return Unit.a;
            case 3:
                int i6 = WebActivity.R;
                String mCurLoadUrl = ((MyWebViewClient) webActivity.F.getValue()).getMCurLoadUrl();
                if (mCurLoadUrl == null || mCurLoadUrl.length() == 0) {
                    WebPageConfig webPageConfig = webActivity.E;
                    if (webPageConfig != null && (pageUrl = webPageConfig.getPageUrl()) != null) {
                        webActivity.M(pageUrl);
                    }
                } else {
                    webActivity.M(mCurLoadUrl);
                }
                return Unit.a;
            case 4:
                int i7 = WebActivity.R;
                WebView webView = webActivity.P;
                if (webView != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        ((wa) webActivity.C()).t.removeView(webView);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    try {
                        webView.removeJavascriptInterface("Android");
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th2) {
                        px8 px8Var3 = Result.Companion;
                        js1.u(th2);
                    }
                    try {
                        webView.removeJavascriptInterface("Offerwall");
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th3) {
                        px8 px8Var4 = Result.Companion;
                        js1.u(th3);
                    }
                    try {
                        webView.setVisibility(4);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th4) {
                        px8 px8Var5 = Result.Companion;
                        js1.u(th4);
                    }
                    try {
                        try {
                            webView.stopLoading();
                            webView.setWebChromeClient(null);
                            webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
                            webView.clearMatches();
                            webView.clearFormData();
                            webView.setTag(null);
                            webView.setOnTouchListener(null);
                            webView.setOnKeyListener(null);
                            webView.setOnFocusChangeListener(null);
                            webView.removeAllViews();
                            WebView webView2 = webActivity.P;
                            if (webView2 != null) {
                                webView2.destroy();
                            }
                            webActivity.P = null;
                            ((wa) webActivity.C()).q.i();
                            unit = Unit.a;
                        } catch (Throwable unused) {
                            WebView webView3 = webActivity.P;
                            if (webView3 != null) {
                                webView3.destroy();
                            }
                            webActivity.P = null;
                            px8 px8Var6 = Result.Companion;
                            ((wa) webActivity.C()).q.i();
                            unit = Unit.a;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th5) {
                        px8 px8Var7 = Result.Companion;
                        js1.u(th5);
                    }
                    break;
                }
                return Unit.a;
            case 5:
                ((xw5) webActivity.J.getValue()).dismiss();
                return Unit.a;
            default:
                ((xw5) webActivity.J.getValue()).dismiss();
                return Unit.a;
        }
    }
}
