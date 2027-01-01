package com.bytedance.sdk.openadsdk.utils;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes4.dex */
public class htf {
    public static String ycx(WebView webView, int i2) {
        if (webView == null) {
            return "";
        }
        String userAgentString = webView.getSettings().getUserAgentString();
        if (TextUtils.isEmpty(userAgentString)) {
            return "";
        }
        return userAgentString + " open_news open_news_u_s/" + i2;
    }

    public static void ycx(Uri uri, com.bytedance.sdk.openadsdk.core.kgy kgyVar) {
        if (kgyVar == null || !kgyVar.ycx(uri)) {
            return;
        }
        try {
            kgyVar.zb(uri);
        } catch (Exception e) {
            com.bytedance.sdk.openadsdk.oty.sya.ycx(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "cf0Phwq4bsK1Xt5Rnw==", "U+8jkQ+5WsSIT9pc", 22);
            e.toString();
        }
    }
}
