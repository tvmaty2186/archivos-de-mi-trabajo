package com.google.ads.interactivemedia.pal;

import defpackage.j2b;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
final class zze extends zzp {
    private String zza;
    private String zzb;
    private String zzc;

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzp zza(String str) {
        if (str != null) {
            this.zzc = str;
            return this;
        }
        j2b.o("Null correlator");
        return null;
    }

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzp zzb(String str) {
        if (str != null) {
            this.zza = str;
            return this;
        }
        j2b.o("Null palVersion");
        return null;
    }

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzp zzc(String str) {
        this.zzb = str;
        return this;
    }

    @Override // com.google.ads.interactivemedia.pal.zzp
    public final zzq zzd() {
        String str;
        String str2;
        String str3 = this.zza;
        if (str3 != null && (str = this.zzb) != null && (str2 = this.zzc) != null) {
            return new zzg(str3, str, str2, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.zza == null) {
            sb.append(" palVersion");
        }
        if (this.zzb == null) {
            sb.append(" sdkVersion");
        }
        if (this.zzc == null) {
            sb.append(" correlator");
        }
        j2b.h("Missing required properties:".concat(sb.toString()));
        return null;
    }
}
