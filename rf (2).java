package io.adjoe.core.net;

import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class rf extends WebChromeClient {
    public final /* synthetic */ wf a;

    public rf(wf wfVar) {
        this.a = wfVar;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
        wf.a(this.a, "onJsAlert", webView, str, new Object[]{str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
        wf.a(this.a, "onJsConfirm", webView, str, new Object[]{str2});
        jsResult.cancel();
        return true;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        wf.a(this.a, "onJsPrompt", webView, str, new Object[]{str2, str3});
        jsPromptResult.cancel();
        return true;
    }
}
