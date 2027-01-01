package com.google.android.gms.internal.ads;

import java.security.spec.ECParameterSpec;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxg {
    public static final zzhxg zza = new zzhxg("NIST_P256", zzhoc.zza);
    public static final zzhxg zzb = new zzhxg("NIST_P384", zzhoc.zzb);
    public static final zzhxg zzc = new zzhxg("NIST_P521", zzhoc.zzc);
    private final String zzd;
    private final ECParameterSpec zze;

    private zzhxg(String str, ECParameterSpec eCParameterSpec) {
        this.zzd = str;
        this.zze = eCParameterSpec;
    }

    public final String toString() {
        return this.zzd;
    }

    public final ECParameterSpec zza() {
        return this.zze;
    }
}
