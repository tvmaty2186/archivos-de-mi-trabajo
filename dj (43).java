package com.bytedance.sdk.openadsdk.core.widget.ycx;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.kgy;
import com.bytedance.sdk.openadsdk.core.syc;
import com.bytedance.sdk.openadsdk.dj.ry;
import com.bytedance.sdk.openadsdk.utils.htf;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class dj extends WebChromeClient {
    private static final String ycx = "WebChromeClient";
    private com.bytedance.sdk.openadsdk.common.lud dj;
    private ry sya;
    private final kgy zb;

    public dj(kgy kgyVar, ry ryVar) {
        this.zb = kgyVar;
        this.sya = ryVar;
    }

    private boolean ycx(@NonNull final String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            if (str.regionMatches(true, 0, "bytedance:", 0, 10)) {
                syc.sya().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.widget.ycx.dj.1
                    @Override // java.lang.Runnable
                    public void run() {
                        htf.ycx(Uri.parse(str), dj.this.zb);
                    }
                });
                return true;
            }
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V+SSRBLl9iZdP1UuFFLc=", "b9oakAGfYdWPR9J+gBilJk8=", "U+8jkQ+5SsiOWdhRiTylO0jvKpA=", 80);
        }
        return false;
    }

    @Override // android.webkit.WebChromeClient
    @Nullable
    public Bitmap getDefaultVideoPoster() {
        return Bitmap.createBitmap(10, 10, Bitmap.Config.ARGB_8888);
    }

    @Override // android.webkit.WebChromeClient
    public boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        if (consoleMessage != null && !TextUtils.isEmpty(consoleMessage.message())) {
            boolean zYcx = ycx(consoleMessage.message());
            com.bytedance.sdk.component.utils.htf.ycx(ycx, "onConsoleMessage: " + consoleMessage.message());
            if (zYcx) {
                return true;
            }
        }
        return super.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public void onProgressChanged(WebView webView, int i2) {
        super.onProgressChanged(webView, i2);
        ry ryVar = this.sya;
        if (ryVar != null) {
            ryVar.ycx(webView, i2);
        }
        com.bytedance.sdk.openadsdk.common.lud ludVar = this.dj;
        if (ludVar != null) {
            ludVar.ycx(webView, i2);
        }
    }

    @Override // android.webkit.WebChromeClient
    public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        super.onShowCustomView(view, customViewCallback);
    }

    public dj(kgy kgyVar, ry ryVar, com.bytedance.sdk.openadsdk.common.lud ludVar) {
        this(kgyVar, ryVar);
        this.dj = ludVar;
    }

    public dj(kgy kgyVar) {
        this.zb = kgyVar;
    }

    @Override // android.webkit.WebChromeClient
    public void onConsoleMessage(String str, int i2, String str2) {
        if (!TextUtils.isEmpty(str)) {
            ycx(str);
        }
        super.onConsoleMessage(str, i2, str2);
    }
}
