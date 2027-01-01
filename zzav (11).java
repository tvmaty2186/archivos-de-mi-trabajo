package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.impl.data.WebViewInitData;
import defpackage.dv9;
import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzav extends zzak {
    private final WebViewInitData zza;
    private final zzaa zzb;

    public zzav(WebViewInitData webViewInitData, zzaa zzaaVar) {
        if (webViewInitData == null) {
            j2b.o("Null webViewInitData");
            throw null;
        }
        this.zza = webViewInitData;
        this.zzb = zzaaVar;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzak) {
            zzak zzakVar = (zzak) obj;
            if (this.zza.equals(zzakVar.zza()) && this.zzb.equals(zzakVar.zzb())) {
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
        StringBuilder sb = new StringBuilder(length + 63 + string2.length() + 1);
        dv9.x(sb, "BridgeInitComponent{webViewInitData=", string, ", adsLoaderChannelListener=", string2);
        sb.append("}");
        return sb.toString();
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzak
    public final WebViewInitData zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzak
    public final zzaa zzb() {
        return this.zzb;
    }
}
