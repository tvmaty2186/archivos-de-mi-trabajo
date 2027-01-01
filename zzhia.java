package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhia {
    public static final zzhia zza = new zzhia("SHA1");
    public static final zzhia zzb = new zzhia("SHA224");
    public static final zzhia zzc = new zzhia("SHA256");
    public static final zzhia zzd = new zzhia("SHA384");
    public static final zzhia zze = new zzhia("SHA512");
    private final String zzf;

    private zzhia(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
