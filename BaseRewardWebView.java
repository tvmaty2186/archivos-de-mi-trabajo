package com.newleaf.app.android.victor.webReward;

import android.content.Context;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.newleaf.app.android.victor.config.MyWebChromeClient;
import com.newleaf.app.android.victor.config.MyWebViewClient;
import defpackage.ae;
import defpackage.bxb;
import defpackage.gx;
import defpackage.ji1;
import defpackage.js1;
import defpackage.qd0;
import defpackage.spb;
import defpackage.xc0;
import defpackage.xg0;
import defpackage.zy5;
import defpackage.zy8;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\b&\u0018\u00002\u00020\u0001:\u0001*B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001e\u001a\u00020\u00198FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010#\u001a\u00020\u001f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\"R\"\u0010)\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010\u0018\"\u0004\b'\u0010(¨\u0006+"}, d2 = {"Lcom/newleaf/app/android/victor/webReward/BaseRewardWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "", "style", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lzy8;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setWebViewListener", "(Lzy8;)V", "Lkotlin/Function0;", "setRendererGoneListener", "(Lkotlin/jvm/functions/Function0;)V", "", "enable", "setDisableTouchEvent", "(Z)V", "", "getCurLoadUrl", "()Ljava/lang/String;", "Lcom/newleaf/app/android/victor/config/MyWebViewClient;", "a", "Lkotlin/Lazy;", "getMWebClient", "()Lcom/newleaf/app/android/victor/config/MyWebViewClient;", "mWebClient", "Lcom/newleaf/app/android/victor/config/MyWebChromeClient;", "b", "getMChromeClient", "()Lcom/newleaf/app/android/victor/config/MyWebChromeClient;", "mChromeClient", "c", "Ljava/lang/String;", "getTag", "setTag", "(Ljava/lang/String;)V", "tag", "xg0", "common"}, k = 1, mv = {2, 3, 0}, xi = 48)
public abstract class BaseRewardWebView extends WebView {
    public static final /* synthetic */ int e = 0;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Lazy mWebClient;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Lazy mChromeClient;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public String tag;
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseRewardWebView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        context.getClass();
        this.mWebClient = kotlin.a.b(new qd0(this, 1));
        this.mChromeClient = kotlin.a.b(new xc0(4));
        this.tag = "BaseRewardWebView";
        setBackgroundColor(-16777216);
        WebSettings settings = getSettings();
        this.tag = "EarnWebView";
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(ji1.w(getContext()) ? -1 : 1);
        settings.setUseWideViewPort(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        settings.setLoadWithOverviewMode(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowContentAccess(true);
        settings.setAllowFileAccess(true);
        settings.setTextZoom(100);
        settings.setMixedContentMode(0);
        String strI = js1.i(settings.getUserAgentString(), " InternalRSApp/", gx.f());
        zy5.a.f("WebView", "customUA ==> ".concat(strI));
        settings.setUserAgentString(strI);
        try {
            if (bxb.F("PAYMENT_REQUEST")) {
                spb.a(getSettings());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        setWebViewClient(getMWebClient());
        setWebChromeClient(getMChromeClient());
        addJavascriptInterface(new xg0(this), "Android");
        setFocusable(true);
        setFocusableInTouchMode(true);
    }

    public final void a(String str) {
        str.getClass();
        StringsKt.M(str, "\"name\":\"reportEvent\"", false);
        if (!Intrinsics.b(Looper.myLooper(), Looper.getMainLooper())) {
            getHandler().post(new ae(26, this, str));
            return;
        }
        evaluateJavascript("javascript:nativeToWeb(" + str + ")", null);
    }

    public abstract void b(String str);

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.d) {
            return false;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Nullable
    public final String getCurLoadUrl() {
        return getMWebClient().getMCurLoadUrl();
    }

    @NotNull
    public final MyWebChromeClient getMChromeClient() {
        return (MyWebChromeClient) this.mChromeClient.getValue();
    }

    @NotNull
    public final MyWebViewClient getMWebClient() {
        return (MyWebViewClient) this.mWebClient.getValue();
    }

    @Override // android.view.View
    @NotNull
    public final String getTag() {
        return this.tag;
    }

    @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public final void setDisableTouchEvent(boolean enable) {
        this.d = enable;
    }

    public final void setRendererGoneListener(@NotNull Function0<Unit> listener) {
        listener.getClass();
        getMWebClient().setRendererGoneListener(listener);
    }

    public final void setTag(@NotNull String str) {
        str.getClass();
        this.tag = str;
    }

    public final void setWebViewListener(@NotNull zy8 listener) {
        listener.getClass();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseRewardWebView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        context.getClass();
    }
}
