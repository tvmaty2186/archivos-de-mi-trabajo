package com.google.android.gms.internal.ads;

import android.annotation.SuppressLint;
import android.os.Build;
import android.webkit.WebView;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfyl extends zzfyk {
    @SuppressLint({"SetJavaScriptEnabled"})
    public zzfyl(String str, WebView webView) {
        super(str);
        if (Build.VERSION.SDK_INT >= 26 && zzfxb.zza(zzfxw.zza().zzb()).zzb()) {
            webView.setWebViewClient(new zzfzr(webView.getWebViewClient()));
        }
        if (!webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        zzc(webView);
    }
}
