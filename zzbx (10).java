package com.google.ads.interactivemedia.v3.impl;

import android.net.Uri;
import android.webkit.WebView;
import defpackage.lqb;
import defpackage.npb;
import defpackage.rh5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzbx implements lqb {
    final /* synthetic */ zzcj zza;

    public zzbx(zzcj zzcjVar) {
        Objects.requireNonNull(zzcjVar);
        this.zza = zzcjVar;
    }

    @Override // defpackage.lqb
    public final void onPostMessage(WebView webView, npb npbVar, Uri uri, boolean z, rh5 rh5Var) {
        this.zza.zzg(npbVar.a(), "4");
    }
}
