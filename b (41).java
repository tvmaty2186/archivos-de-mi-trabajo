package io.adjoe.core.net;

import android.content.Intent;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import io.adjoe.sdk.internal.AdjoeActivity;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes8.dex */
public final class b extends WebChromeClient {
    public final /* synthetic */ AdjoeActivity a;

    public b(AdjoeActivity adjoeActivity) {
        this.a = adjoeActivity;
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onShowFileChooser(WebView webView, ValueCallback valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
        ValueCallback valueCallback2 = this.a.o;
        if (valueCallback2 != null) {
            valueCallback2.onReceiveValue(null);
        }
        this.a.o = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType("image/*");
        this.a.startActivityForResult(Intent.createChooser(intent, null), 1);
        return true;
    }
}
