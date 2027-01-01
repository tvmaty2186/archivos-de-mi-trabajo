package com.google.ads.interactivemedia.omid.library.adsession;

import com.google.ads.interactivemedia.v3.internal.zzdd;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzl {
    private final String zza = "Google1";
    private final String zzb = "3.38.0";

    private zzl(String str, String str2) {
    }

    public static zzl zza(String str, String str2) {
        zzdd.zzc("Google1", "Name is null or empty");
        zzdd.zzc("3.38.0", "Version is null or empty");
        return new zzl("Google1", "3.38.0");
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}
