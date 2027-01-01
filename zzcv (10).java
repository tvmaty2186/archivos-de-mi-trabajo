package com.google.ads.interactivemedia.v3.internal;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcv extends WebViewClient {
    final /* synthetic */ zzcx zza;

    public zzcv(zzcx zzcxVar) {
        Objects.requireNonNull(zzcxVar);
        this.zza = zzcxVar;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String string = renderProcessGoneDetail.toString();
        String strValueOf = String.valueOf(webView);
        new StringBuilder(String.valueOf(string).length() + 36 + strValueOf.length());
        zzcx zzcxVar = this.zza;
        if (zzcxVar.zzd() == webView) {
            zzcxVar.zzc(null);
        }
        webView.destroy();
        return true;
    }
}
