package com.google.ads.interactivemedia.v3.impl;

import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.ads.interactivemedia.v3.internal.zzgd;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzs extends WebViewClient {
    final /* synthetic */ zzgd zza;
    final /* synthetic */ Function zzb;

    public zzs(zzt zztVar, zzgd zzgdVar, Function function) {
        this.zza = zzgdVar;
        this.zzb = function;
        Objects.requireNonNull(zztVar);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (!this.zza.zza(str)) {
            return true;
        }
        this.zzb.apply(null);
        return true;
    }
}
