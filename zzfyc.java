package com.google.android.gms.internal.ads;

import android.net.Uri;
import android.webkit.WebView;
import defpackage.lqb;
import defpackage.npb;
import defpackage.rh5;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
final class zzfyc implements lqb {
    final /* synthetic */ zzfyd zza;

    public zzfyc(zzfyd zzfydVar) {
        Objects.requireNonNull(zzfydVar);
        this.zza = zzfydVar;
    }

    @Override // defpackage.lqb
    public final void onPostMessage(WebView webView, npb npbVar, Uri uri, boolean z, rh5 rh5Var) {
        this.zza.zzc(npbVar.a());
    }
}
