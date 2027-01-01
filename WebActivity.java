package com.newleaf.app.android.victor.common;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.WebBackForwardList;
import android.webkit.WebHistoryItem;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.ProgressBar;
import androidx.appcompat.widget.AppCompatTextView;
import com.crazymaple.common.base.AppConfig;
import com.jeremyliao.liveeventbus.LiveEventBus;
import com.mbridge.msdk.MBridgeConstans;
import com.newleaf.app.android.victor.R;
import com.newleaf.app.android.victor.base.mvvm.BaseVMActivity;
import com.newleaf.app.android.victor.common.WebActivity;
import com.newleaf.app.android.victor.config.AppConstants;
import com.newleaf.app.android.victor.config.CommonWebViewConfigKt;
import com.newleaf.app.android.victor.config.EventBusConfigKt;
import com.newleaf.app.android.victor.config.ModuleConfig;
import com.newleaf.app.android.victor.config.MyWebChromeClient;
import com.newleaf.app.android.victor.config.MyWebViewClient;
import com.newleaf.app.android.victor.config.WebLoadStatus;
import com.newleaf.app.android.victor.config.WebPageConfig;
import defpackage.b72;
import defpackage.cfa;
import defpackage.ehb;
import defpackage.goa;
import defpackage.gx;
import defpackage.iu9;
import defpackage.jc7;
import defpackage.ji1;
import defpackage.js1;
import defpackage.l7a;
import defpackage.lt8;
import defpackage.px8;
import defpackage.qmb;
import defpackage.r32;
import defpackage.r34;
import defpackage.rv;
import defpackage.smb;
import defpackage.uw4;
import defpackage.vmb;
import defpackage.wa;
import defpackage.x57;
import defpackage.xi9;
import defpackage.zy5;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0002\u0006\u0007B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/newleaf/app/android/victor/common/WebActivity;", "Lcom/newleaf/app/android/victor/base/mvvm/BaseVMActivity;", "Lwa;", "Lx57;", "<init>", "()V", "ofa", "vmb", MBridgeConstans.DYNAMIC_VIEW_WX_APP}, k = 1, mv = {2, 3, 0}, xi = 48)
public final class WebActivity extends BaseVMActivity<wa, x57> {
    public static final /* synthetic */ int R = 0;
    public WebPageConfig E;
    public final Lazy F;
    public final Lazy G;
    public int H;
    public boolean I;
    public final Lazy J;
    public final Handler K;
    public String L;
    public boolean M;
    public boolean N;
    public boolean O;
    public WebView P;
    public final cfa Q;

    public WebActivity() {
        super(0);
        this.F = kotlin.a.b(new smb(this, 0));
        this.G = kotlin.a.b(new ehb(14));
        this.H = ModuleConfig.THIRD_PAY_DO_NOTHING_BACK;
        this.J = kotlin.a.b(new smb(this, 1));
        Looper looperMyLooper = Looper.myLooper();
        looperMyLooper.getClass();
        this.K = new Handler(looperMyLooper);
        this.N = true;
        this.Q = new cfa(this, 7);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int B() {
        return 4;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final int E() {
        return R.layout.activity_web;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void F() {
        String pageUrl;
        Intent intent = getIntent();
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra(CommonWebViewConfigKt.WEBPAGE_CONFIG) : null;
        WebPageConfig webPageConfig = serializableExtra instanceof WebPageConfig ? (WebPageConfig) serializableExtra : null;
        this.E = webPageConfig;
        boolean zIsHiddenNavBar = false;
        if (webPageConfig != null && (pageUrl = webPageConfig.getPageUrl()) != null) {
            WebPageConfig webPageConfig2 = this.E;
            if (!TextUtils.isEmpty(webPageConfig2 != null ? webPageConfig2.getFromSrc() : null)) {
                boolean zM = StringsKt.M(pageUrl, "?", false);
                WebPageConfig webPageConfig3 = this.E;
                if (zM) {
                    pageUrl = js1.i(pageUrl, "&appEntry=", webPageConfig3 != null ? webPageConfig3.getFromSrc() : null);
                } else {
                    pageUrl = js1.i(pageUrl, "?appEntry=", webPageConfig3 != null ? webPageConfig3.getFromSrc() : null);
                }
            }
            String strI = js1.i(StringsKt.M(pageUrl, "?", false) ? js1.i(pageUrl, "&lang=", r32.s()) : js1.i(pageUrl, "?lang=", r32.s()), "&channel=AVG10003&clientVer=", gx.f());
            WebPageConfig webPageConfig4 = this.E;
            if (webPageConfig4 != null) {
                webPageConfig4.setPageUrl(strI);
            }
        }
        WebPageConfig webPageConfig5 = this.E;
        String pageUrl2 = webPageConfig5 != null ? webPageConfig5.getPageUrl() : null;
        if (pageUrl2 == null || !StringsKt.M(pageUrl2, "isHiddenNavBar=1", false)) {
            WebPageConfig webPageConfig6 = this.E;
            if (webPageConfig6 != null) {
                zIsHiddenNavBar = webPageConfig6.isHiddenNavBar();
            }
        } else {
            zIsHiddenNavBar = true;
        }
        this.I = zIsHiddenNavBar;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void G() {
        String pageTitle;
        try {
            L();
            wa waVar = (wa) C();
            uw4 uw4Var = waVar.s;
            if (this.I) {
                uw4Var.t.setVisibility(8);
                ProgressBar progressBar = waVar.r;
                ViewGroup.LayoutParams layoutParams = progressBar.getLayoutParams();
                layoutParams.getClass();
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.topMargin = goa.e(25.0f);
                progressBar.setLayoutParams(marginLayoutParams);
            } else {
                uw4Var.r.setVisibility(4);
                WebPageConfig webPageConfig = this.E;
                if (webPageConfig != null && (pageTitle = webPageConfig.getPageTitle()) != null) {
                    uw4Var.v.setText(pageTitle);
                }
                goa.n(new smb(this, 2), uw4Var.q);
            }
            waVar.q.setOnClickRefresh(new smb(this, 3));
            r34.g(getOnBackPressedDispatcher(), this, new l7a(this, 24));
        } catch (Exception unused) {
            finish();
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final Class H() {
        return x57.class;
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.BaseVMActivity
    public final void J() {
        final int i2 = 0;
        LiveEventBus.get(CommonWebViewConfigKt.WEBVIEW_PAGE_LOAD_STATUS).observe(this, new jc7(this) { // from class: rmb
            public final /* synthetic */ WebActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                boolean zB;
                String pageTitle;
                int i3 = i2;
                WebActivity webActivity = this.b;
                switch (i3) {
                    case 0:
                        int i4 = WebActivity.R;
                        try {
                            obj.getClass();
                            WebLoadStatus webLoadStatus = (WebLoadStatus) obj;
                            WebView webView = webActivity.P;
                            cfa cfaVar = webActivity.Q;
                            Handler handler = webActivity.K;
                            if (webView != null) {
                                int statusType = webLoadStatus.getStatusType();
                                zB = statusType != 1 ? (statusType == 2 || statusType == 3) ? Intrinsics.b(webLoadStatus.getInstance(), (MyWebViewClient) webActivity.F.getValue()) : false : Intrinsics.b(webLoadStatus.getInstance(), (MyWebChromeClient) webActivity.G.getValue());
                            }
                            if (zB) {
                                int statusType2 = webLoadStatus.getStatusType();
                                if (statusType2 != 1) {
                                    if (statusType2 != 2) {
                                        if (statusType2 == 3) {
                                            webActivity.O = true;
                                            ((wa) webActivity.C()).q.i();
                                            handler.removeCallbacks(cfaVar);
                                        } else if (statusType2 != 4) {
                                            ((wa) webActivity.C()).q.i();
                                        }
                                        break;
                                    } else {
                                        WebPageConfig webPageConfig = webActivity.E;
                                        if (webPageConfig != null && webActivity.N && Intrinsics.b(webPageConfig.getFromPage(), "deeplink")) {
                                            webActivity.N = false;
                                            break;
                                        }
                                    }
                                } else {
                                    if (!webActivity.O) {
                                        Object param = webLoadStatus.getParam();
                                        param.getClass();
                                        if (((Integer) param).intValue() < 100) {
                                            ((wa) webActivity.C()).r.setVisibility(0);
                                            ProgressBar progressBar = ((wa) webActivity.C()).r;
                                            Object param2 = webLoadStatus.getParam();
                                            param2.getClass();
                                            progressBar.setProgress(((Integer) param2).intValue());
                                        } else {
                                            ((wa) webActivity.C()).r.setVisibility(8);
                                            ((wa) webActivity.C()).q.f();
                                            handler.removeCallbacks(cfaVar);
                                        }
                                    }
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                    default:
                        String str = (String) obj;
                        WebPageConfig webPageConfig2 = webActivity.E;
                        String pageTitle2 = webPageConfig2 != null ? webPageConfig2.getPageTitle() : null;
                        if (pageTitle2 == null || pageTitle2.length() == 0) {
                            if (str == null) {
                                AppCompatTextView appCompatTextView = ((wa) webActivity.C()).s.v;
                                WebPageConfig webPageConfig3 = webActivity.E;
                                if (webPageConfig3 == null || (pageTitle = webPageConfig3.getPageTitle()) == null) {
                                    pageTitle = "";
                                }
                                appCompatTextView.setText(pageTitle);
                            } else {
                                ((wa) webActivity.C()).s.v.setText(str);
                            }
                        }
                        break;
                }
            }
        });
        final int i3 = 1;
        LiveEventBus.get(CommonWebViewConfigKt.LOAD_TITLE_SUC, String.class).observe(this, new jc7(this) { // from class: rmb
            public final /* synthetic */ WebActivity b;

            {
                this.b = this;
            }

            @Override // defpackage.jc7
            public final void onChanged(Object obj) {
                boolean zB;
                String pageTitle;
                int i4 = i3;
                WebActivity webActivity = this.b;
                switch (i4) {
                    case 0:
                        int i5 = WebActivity.R;
                        try {
                            obj.getClass();
                            WebLoadStatus webLoadStatus = (WebLoadStatus) obj;
                            WebView webView = webActivity.P;
                            cfa cfaVar = webActivity.Q;
                            Handler handler = webActivity.K;
                            if (webView != null) {
                                int statusType = webLoadStatus.getStatusType();
                                zB = statusType != 1 ? (statusType == 2 || statusType == 3) ? Intrinsics.b(webLoadStatus.getInstance(), (MyWebViewClient) webActivity.F.getValue()) : false : Intrinsics.b(webLoadStatus.getInstance(), (MyWebChromeClient) webActivity.G.getValue());
                            }
                            if (zB) {
                                int statusType2 = webLoadStatus.getStatusType();
                                if (statusType2 != 1) {
                                    if (statusType2 != 2) {
                                        if (statusType2 == 3) {
                                            webActivity.O = true;
                                            ((wa) webActivity.C()).q.i();
                                            handler.removeCallbacks(cfaVar);
                                        } else if (statusType2 != 4) {
                                            ((wa) webActivity.C()).q.i();
                                        }
                                        break;
                                    } else {
                                        WebPageConfig webPageConfig = webActivity.E;
                                        if (webPageConfig != null && webActivity.N && Intrinsics.b(webPageConfig.getFromPage(), "deeplink")) {
                                            webActivity.N = false;
                                            break;
                                        }
                                    }
                                } else {
                                    if (!webActivity.O) {
                                        Object param = webLoadStatus.getParam();
                                        param.getClass();
                                        if (((Integer) param).intValue() < 100) {
                                            ((wa) webActivity.C()).r.setVisibility(0);
                                            ProgressBar progressBar = ((wa) webActivity.C()).r;
                                            Object param2 = webLoadStatus.getParam();
                                            param2.getClass();
                                            progressBar.setProgress(((Integer) param2).intValue());
                                        } else {
                                            ((wa) webActivity.C()).r.setVisibility(8);
                                            ((wa) webActivity.C()).q.f();
                                            handler.removeCallbacks(cfaVar);
                                        }
                                    }
                                    break;
                                }
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                            return;
                        }
                        break;
                    default:
                        String str = (String) obj;
                        WebPageConfig webPageConfig2 = webActivity.E;
                        String pageTitle2 = webPageConfig2 != null ? webPageConfig2.getPageTitle() : null;
                        if (pageTitle2 == null || pageTitle2.length() == 0) {
                            if (str == null) {
                                AppCompatTextView appCompatTextView = ((wa) webActivity.C()).s.v;
                                WebPageConfig webPageConfig3 = webActivity.E;
                                if (webPageConfig3 == null || (pageTitle = webPageConfig3.getPageTitle()) == null) {
                                    pageTitle = "";
                                }
                                appCompatTextView.setText(pageTitle);
                            } else {
                                ((wa) webActivity.C()).s.v.setText(str);
                            }
                        }
                        break;
                }
            }
        });
    }

    public final void K() {
        WebBackForwardList webBackForwardListCopyBackForwardList;
        if (this.H != 10001) {
            WebPageConfig webPageConfig = this.E;
            if (!(webPageConfig != null ? webPageConfig.isCanExitPage() : false)) {
                WebView webView = this.P;
                WebHistoryItem currentItem = (webView == null || (webBackForwardListCopyBackForwardList = webView.copyBackForwardList()) == null) ? null : webBackForwardListCopyBackForwardList.getCurrentItem();
                if (currentItem == null) {
                    finish();
                    return;
                }
                currentItem.getOriginalUrl();
                WebView webView2 = this.P;
                if (webView2 == null || !webView2.canGoBack()) {
                    finish();
                    return;
                }
                WebView webView3 = this.P;
                if (webView3 != null) {
                    webView3.goBack();
                    return;
                }
                return;
            }
        }
        finish();
    }

    public final void L() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Class<?> jsClass;
        String jsName;
        String pageUrl;
        if (this.P == null) {
            this.P = new WebView(this);
        }
        WebView webView = this.P;
        if (webView != null) {
            WebSettings settings = webView.getSettings();
            if (settings != null) {
                settings.setJavaScriptEnabled(true);
            }
            if (settings != null) {
                settings.setCacheMode(ji1.w(AppConfig.INSTANCE.getApplication()) ? -1 : 1);
            }
            if (settings != null) {
                settings.setUseWideViewPort(true);
            }
            if (settings != null) {
                settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
            }
            if (settings != null) {
                settings.setLoadWithOverviewMode(true);
            }
            if (settings != null) {
                settings.setDomStorageEnabled(true);
            }
            if (settings != null) {
                settings.setAllowContentAccess(true);
            }
            if (settings != null) {
                settings.setAllowFileAccess(true);
            }
            if (settings != null) {
                settings.setTextZoom(100);
            }
            if (settings != null) {
                settings.setMixedContentMode(0);
            }
            WebView webView2 = this.P;
            if (webView2 != null) {
                webView2.setBackgroundColor(Color.parseColor("#000000"));
            }
            Lazy lazy = this.F;
            ((MyWebViewClient) lazy.getValue()).setRendererGoneListener(new smb(this, 4));
            WebView webView3 = this.P;
            if (webView3 != null) {
                webView3.setWebViewClient((MyWebViewClient) lazy.getValue());
            }
            WebView webView4 = this.P;
            if (webView4 != null) {
                webView4.setWebChromeClient((MyWebChromeClient) this.G.getValue());
            }
            WebPageConfig webPageConfig = this.E;
            String str = "Android";
            if ((webPageConfig != null ? webPageConfig.getJsClass() : null) == null) {
                WebView webView5 = this.P;
                if (webView5 != null) {
                    webView5.addJavascriptInterface(new vmb(this, this), "Android");
                }
            } else {
                WebPageConfig webPageConfig2 = this.E;
                if (webPageConfig2 != null && (jsClass = webPageConfig2.getJsClass()) != null) {
                    Object objNewInstance = jsClass.getConstructor(null).newInstance(null);
                    WebView webView6 = this.P;
                    if (webView6 != null) {
                        WebPageConfig webPageConfig3 = this.E;
                        if (webPageConfig3 != null && (jsName = webPageConfig3.getJsName()) != null) {
                            str = jsName;
                        }
                        webView6.addJavascriptInterface(objNewInstance, str);
                    }
                }
            }
            WebView webView7 = this.P;
            if (webView7 != null) {
                webView7.addJavascriptInterface(new iu9(this), "Offerwall");
            }
            WebPageConfig webPageConfig4 = this.E;
            if (webPageConfig4 != null && (pageUrl = webPageConfig4.getPageUrl()) != null) {
                if (ji1.w(this)) {
                    M(pageUrl);
                } else {
                    ((wa) C()).q.i();
                }
            }
            ((wa) C()).t.addView(this.P);
            WebPageConfig webPageConfig5 = this.E;
            rv.C("==========", webPageConfig5 != null ? webPageConfig5.getPageUrl() : null);
        }
    }

    public final void M(String str) {
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "WebActivity(),load url --> " + str);
        this.O = false;
        WebView webView = this.P;
        if (webView != null) {
            webView.loadUrl(str);
        }
        Handler handler = this.K;
        cfa cfaVar = this.Q;
        handler.removeCallbacks(cfaVar);
        ((wa) C()).q.e();
        handler.postDelayed(cfaVar, 15000L);
    }

    public final void N(String str) {
        zy5 zy5Var = zy5.a;
        zy5.a.f("reelshort", "WebActivity, loadUrl==>".concat(str));
        WebView webView = this.P;
        if (webView != null) {
            webView.loadUrl(str);
        }
    }

    @Override // android.app.Activity
    public final void finish() {
        LiveEventBus.get(EventBusConfigKt.EVENT_PAYPAL_PAY_EXIT).post(Integer.valueOf(this.H));
        if (TextUtils.isEmpty(this.L) || !this.M) {
            setResult(AppConstants.H5_COMMON_ACTIVITY_RESULT_CODE);
        } else {
            setResult(10011);
        }
        super.finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        b72 b72Var = xi9.a;
        xi9.b(i2, i3, intent);
        if (i2 == 100) {
            try {
                if (isDestroyed()) {
                    return;
                }
                ((wa) C()).q.e();
                getWindow().getDecorView().postDelayed(new qmb(this, 0), 500L);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        Unit unit;
        Unit unit2;
        super.onDestroy();
        WebView webView = this.P;
        if (webView != null) {
            try {
                px8 px8Var = Result.Companion;
                ((wa) C()).t.removeView(this.P);
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th) {
                px8 px8Var2 = Result.Companion;
                js1.u(th);
            }
            try {
                WebView webView2 = this.P;
                if (webView2 != null) {
                    webView2.removeJavascriptInterface("Android");
                    unit2 = Unit.a;
                } else {
                    unit2 = null;
                }
                Result.m806constructorimpl(unit2);
            } catch (Throwable th2) {
                px8 px8Var3 = Result.Companion;
                js1.u(th2);
            }
            try {
                WebView webView3 = this.P;
                if (webView3 != null) {
                    webView3.removeJavascriptInterface("Offerwall");
                    unit = Unit.a;
                } else {
                    unit = null;
                }
                Result.m806constructorimpl(unit);
            } catch (Throwable th3) {
                px8 px8Var4 = Result.Companion;
                js1.u(th3);
            }
            try {
                WebView webView4 = this.P;
                if (webView4 != null) {
                    webView4.setWebChromeClient(null);
                }
                Result.m806constructorimpl(Unit.a);
            } catch (Throwable th4) {
                px8 px8Var5 = Result.Companion;
                js1.u(th4);
            }
            webView.removeAllViews();
            webView.destroy();
            this.P = null;
        }
        this.K.removeCallbacks(this.Q);
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        ((x57) D()).g("main_scene", "h5_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        com.newleaf.app.android.victor.base.mvvm.a.f(D(), "main_scene", "h5_page", com.newleaf.app.android.victor.fcm.b.d != null ? "push" : lt8.a.a, null, false, null, com.newleaf.app.android.victor.fcm.b.d, 56);
        com.newleaf.app.android.victor.fcm.b.d = null;
        lt8.a.s1("h5_page");
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void x() {
    }

    @Override // com.newleaf.app.android.victor.base.mvvm.CommonActivity
    public final void r(Resources resources) {
    }
}
