package com.google.ads.interactivemedia.v3.internal;

import android.webkit.WebView;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzcj implements Runnable {
    final /* synthetic */ WebView zza;
    final /* synthetic */ String zzb;

    public zzcj(zzck zzckVar, WebView webView, String str) {
        this.zza = webView;
        this.zzb = str;
        Objects.requireNonNull(zzckVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzck.zzk(this.zza, this.zzb);
    }
}
