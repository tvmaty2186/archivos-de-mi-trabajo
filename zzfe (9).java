package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import com.google.ads.interactivemedia.v3.impl.JavaScriptMessage;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzfe implements com.google.ads.interactivemedia.v3.impl.zzby {
    private final WebView zza;
    private boolean zzb = false;

    @Nullable
    private com.google.ads.interactivemedia.omid.library.adsession.zzj zzc = null;

    private zzfe(WebView webView, zzff zzffVar) {
        this.zza = webView;
    }

    public static zzfe zza(Context context, WebView webView) {
        zzfe zzfeVar = new zzfe(webView, new zzff());
        zzbt.zza(context);
        zzfeVar.zze();
        return zzfeVar;
    }

    private final void zze() {
        try {
            this.zzc = com.google.ads.interactivemedia.omid.library.adsession.zzj.zza(zzff.zza("Google1", "3.38.0"), this.zza, false);
        } catch (UnsupportedOperationException unused) {
        }
    }

    @Nullable
    public final com.google.ads.interactivemedia.omid.library.adsession.zzj zzb() {
        return this.zzc;
    }

    public final boolean zzc() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzby
    public final void zzd(JavaScriptMessage javaScriptMessage) {
        boolean z;
        JavaScriptMessage.MsgType msgType = JavaScriptMessage.MsgType.activate;
        int iOrdinal = javaScriptMessage.zzb().ordinal();
        if (iOrdinal == 58) {
            z = true;
        } else if (iOrdinal != 59) {
            return;
        } else {
            z = false;
        }
        this.zzb = z;
    }
}
