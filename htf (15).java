package com.bytedance.sdk.component.ycx;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import defpackage.dv9;
import defpackage.j2b;
import defpackage.l2c;
import defpackage.v10;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes3.dex */
public class htf extends ycx {
    static final /* synthetic */ boolean jc = true;
    protected String fby;
    protected WebView jw;

    public void dj() {
        this.jw.removeJavascriptInterface(this.fby);
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    @JavascriptInterface
    public void invokeMethod(String str) {
        super.invokeMethod(str);
    }

    @SuppressLint({"AddJavascriptInterface"})
    public void sya() {
        if (jc || this.jw != null) {
            this.jw.addJavascriptInterface(this, this.fby);
        } else {
            l2c.o();
        }
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    public void ycx(String str, xkz xkzVar) {
        if (xkzVar == null || TextUtils.isEmpty(xkzVar.fby)) {
            super.ycx(str, xkzVar);
            return;
        }
        String str2 = xkzVar.fby;
        ycx(str, dv9.l(dv9.o("javascript:(function(){   const iframe = document.querySelector(atob('", Base64.encodeToString(("iframe[src=\"" + str2 + "\"").getBytes(), 2), "'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(", str, ", atob('"), Base64.encodeToString(str2.getBytes(), 2), "'));   }})()"));
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    @SuppressLint({"JavascriptInterface", "AddJavascriptInterface"})
    public void zb(jw jwVar) {
        this.jw = jwVar.ycx;
        this.fby = jwVar.sya;
        if (jwVar.ry) {
            return;
        }
        sya();
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    public void zb() {
        super.zb();
        dj();
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    public String ycx() {
        return this.jw.getUrl();
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    public Context ycx(jw jwVar) {
        Context context = jwVar.lud;
        if (context != null) {
            return context;
        }
        WebView webView = jwVar.ycx;
        if (webView != null) {
            return webView.getContext();
        }
        j2b.h("WebView cannot be null!");
        return null;
    }

    @Override // com.bytedance.sdk.component.ycx.ycx
    public void ycx(String str) {
        ycx(str, v10.j(new StringBuilder("javascript:"), this.fby, "._handleMessageFromToutiao(", str, ")"));
    }

    private void ycx(String str, final String str2) {
        if (this.lt || TextUtils.isEmpty(str2)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.ycx.htf.1
            @Override // java.lang.Runnable
            public void run() {
                if (htf.this.lt) {
                    return;
                }
                try {
                    htf.this.jw.evaluateJavascript(str2, null);
                } catch (Throwable th) {
                    com.bytedance.sdk.openadsdk.oty.sya.ycx(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VqjtZ", "bOsvowq5fuWSQ9NaiVXx", "Sfsj", 120);
                }
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.dj.post(runnable);
        } else {
            runnable.run();
        }
    }
}
