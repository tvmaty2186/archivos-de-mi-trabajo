package com.google.ads.interactivemedia.v3.impl;

import android.graphics.Bitmap;
import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.interactivemedia.v3.internal.zzafv;
import com.google.ads.interactivemedia.v3.internal.zzafw;
import com.google.ads.interactivemedia.v3.internal.zzafx;
import com.google.ads.interactivemedia.v3.internal.zzfc;
import com.mbridge.msdk.MBridgeConstans;
import com.unity3d.ads.adplayer.AndroidWebViewClient;
import defpackage.v10;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzch extends WebViewClient {
    final /* synthetic */ zzcj zza;
    private final zzafx zzb;
    private long zzc;

    public zzch(zzcj zzcjVar, zzafx zzafxVar) {
        Objects.requireNonNull(zzcjVar);
        this.zza = zzcjVar;
        this.zzb = zzafxVar;
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        zzafv zzafvVarZza = zzafw.zza();
        zzafvVarZza.zza(this.zzc);
        zzafvVarZza.zzb(System.currentTimeMillis());
        this.zzb.zzc(zzafvVarZza);
        zzfc.zza("Finished loading WebView".concat(String.valueOf(str)));
    }

    @Override // android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.zzc = System.currentTimeMillis();
        zzfc.zza("Started loading WebView".concat(String.valueOf(str)));
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i2, String str, String str2) {
        int length = String.valueOf(i2).length();
        StringBuilder sb = new StringBuilder(length + 8 + String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        v10.r(i2, "Error: ", " ", str, sb);
        sb.append(" ");
        sb.append(str2);
        zzfc.zza(sb.toString());
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        if (Build.VERSION.SDK_INT >= 26) {
            if (renderProcessGoneDetail.didCrash()) {
                zzfc.zzd("IMA SDK web view crashed.");
            } else {
                zzfc.zzd("IMA SDK web view killed.");
            }
            webView.loadUrl(AndroidWebViewClient.BLANK_PAGE);
            this.zza.zzn();
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        boolean zStartsWith = str.startsWith("gmsg://");
        zzcj zzcjVar = this.zza;
        if (zStartsWith) {
            zzcjVar.zzg(str, MBridgeConstans.ENDCARD_URL_TYPE_PL);
            return true;
        }
        zzcjVar.zzo(str);
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        shouldOverrideUrlLoading(webView, webResourceRequest.getUrl().toString());
        return true;
    }
}
