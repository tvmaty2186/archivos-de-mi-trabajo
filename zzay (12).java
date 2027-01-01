package com.google.ads.interactivemedia.v3.impl;

import android.webkit.WebView;
import com.google.ads.interactivemedia.v3.internal.zzfe;
import defpackage.dv9;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzay extends zzcg {
    private final WebView zza;
    private final zzfe zzb;

    public zzay(WebView webView, zzfe zzfeVar) {
        if (webView == null) {
            j2b.o("Null webView");
            throw null;
        }
        this.zza = webView;
        this.zzb = zzfeVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzcg) {
            zzcg zzcgVar = (zzcg) obj;
            if (this.zza.equals(zzcgVar.zza()) && this.zzb.equals(zzcgVar.zzb())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.zza.hashCode() ^ 1000003;
        return this.zzb.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        StringBuilder sb = new StringBuilder(length + 57 + string2.length() + 1);
        dv9.x(sb, "JavaScriptWebViewInitComponent{webView=", string, ", omidInitializer=", string2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcg
    public final WebView zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzcg
    public final zzfe zzb() {
        return this.zzb;
    }
}
