package defpackage;

import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import com.newleaf.app.android.victor.config.WebLoadFailureInfo;
import com.newleaf.app.android.victor.config.WebPageParams;
import com.newleaf.app.android.victor.webReward.EarnRewardWebView;
import com.newleaf.app.android.victor.webReward.fragment.WebFragment2;
import java.util.Stack;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.Regex;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final /* synthetic */ class dnb implements Function0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ WebFragment2 b;

    public /* synthetic */ dnb(WebFragment2 webFragment2, int i2) {
        this.a = i2;
        this.b = webFragment2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EarnRewardWebView earnRewardWebView;
        WebBackForwardList webBackForwardListCopyBackForwardList;
        Unit unit;
        String pageUrl;
        Function0 function0;
        int i2 = this.a;
        WebHistoryItem currentItem = null;
        currentItem = null;
        WebFragment2 webFragment2 = this.b;
        switch (i2) {
            case 0:
                EarnRewardWebView earnRewardWebView2 = webFragment2.g;
                if (earnRewardWebView2 != null && (webBackForwardListCopyBackForwardList = earnRewardWebView2.copyBackForwardList()) != null) {
                    currentItem = webBackForwardListCopyBackForwardList.getCurrentItem();
                }
                if (currentItem == null || (earnRewardWebView = webFragment2.g) == null || !earnRewardWebView.canGoBack()) {
                    webFragment2.x();
                } else {
                    EarnRewardWebView earnRewardWebView3 = webFragment2.g;
                    if (earnRewardWebView3 != null) {
                        earnRewardWebView3.goBack();
                    }
                }
                break;
            case 1:
                Regex regex = WebFragment2.M;
                zy5 zy5Var = zy5.a;
                zy5.a.f("reelshort", "WebFragment2: handleRendererProcessGoneNoRebuild");
                webFragment2.p = true;
                webFragment2.f2428h = true;
                webFragment2.A().removeCallbacks(webFragment2.L);
                webFragment2.K(new WebLoadFailureInfo("renderer_gone", null, null, 6, null));
                EarnRewardWebView earnRewardWebView4 = webFragment2.g;
                if (earnRewardWebView4 != null) {
                    try {
                        px8 px8Var = Result.Companion;
                        Stack stack = kqb.a;
                        kqb.c(earnRewardWebView4, false);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th) {
                        px8 px8Var2 = Result.Companion;
                        js1.u(th);
                    }
                    try {
                        ((s24) webFragment2.k()).q.removeView(webFragment2.g);
                        Result.m806constructorimpl(Unit.a);
                    } catch (Throwable th2) {
                        px8 px8Var3 = Result.Companion;
                        js1.u(th2);
                    }
                    try {
                        try {
                            Stack stack2 = kqb.a;
                            EarnRewardWebView earnRewardWebView5 = webFragment2.g;
                            earnRewardWebView5.getClass();
                            kqb.d(earnRewardWebView5);
                            zy5 zy5Var2 = zy5.a;
                            zy5.a.f("reelshort", "WebFragment2: handleRendererProcessGoneNoRebuild finally show failview");
                            webFragment2.g = null;
                            ((s24) webFragment2.k()).r.i();
                            unit = Unit.a;
                        } catch (Throwable unused) {
                            zy5 zy5Var3 = zy5.a;
                            zy5.a.f("reelshort", "WebFragment2: handleRendererProcessGoneNoRebuild finally show failview");
                            webFragment2.g = null;
                            px8 px8Var4 = Result.Companion;
                            ((s24) webFragment2.k()).r.i();
                            unit = Unit.a;
                        }
                        Result.m806constructorimpl(unit);
                    } catch (Throwable th3) {
                        px8 px8Var5 = Result.Companion;
                        js1.u(th3);
                    }
                }
                break;
            default:
                WebPageParams webPageParams = webFragment2.l;
                String traceId = webPageParams != null ? webPageParams.getTraceId() : null;
                if (traceId == null || traceId.length() == 0 || (function0 = webFragment2.z) == null) {
                    if (webFragment2.g == null) {
                        webFragment2.C();
                    }
                    WebPageParams webPageParams2 = webFragment2.l;
                    if (webPageParams2 == null || (pageUrl = webPageParams2.getPageUrl()) == null) {
                        pageUrl = "";
                    }
                    webFragment2.Q(pageUrl);
                } else {
                    function0.invoke();
                }
                break;
        }
        return Unit.a;
    }
}
