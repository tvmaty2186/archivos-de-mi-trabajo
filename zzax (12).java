package com.google.ads.interactivemedia.v3.impl;

import com.google.ads.interactivemedia.v3.api.customui.UiConfig;
import defpackage.dv9;
import defpackage.ij6;
import defpackage.j2b;
import defpackage.js1;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zzax extends zzbp {
    private final UiConfig zza;
    private final zzbz zzb;
    private final String zzc;

    public zzax(UiConfig uiConfig, zzbz zzbzVar, String str) {
        this.zza = uiConfig;
        this.zzb = zzbzVar;
        if (str != null) {
            this.zzc = str;
        } else {
            j2b.o("Null sessionId");
            throw null;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzbp) {
            zzbp zzbpVar = (zzbp) obj;
            if (this.zza.equals(zzbpVar.zza()) && this.zzb.equals(zzbpVar.zzb()) && this.zzc.equals(zzbpVar.zzc())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode();
        return this.zzc.hashCode() ^ (iHashCode * 1000003);
    }

    public final String toString() {
        String string = this.zza.toString();
        int length = string.length();
        String string2 = this.zzb.toString();
        int length2 = length + 38 + string2.length();
        String str = this.zzc;
        StringBuilder sb = new StringBuilder(js1.d(length2 + 12, 1, str));
        dv9.x(sb, "CustomUiImpl{uiConfig=", string, ", messageSender=", string2);
        return ij6.q(sb, ", sessionId=", str, "}");
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzbp
    public final UiConfig zza() {
        return this.zza;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzbp
    public final zzbz zzb() {
        return this.zzb;
    }

    @Override // com.google.ads.interactivemedia.v3.impl.zzbp
    public final String zzc() {
        return this.zzc;
    }
}
