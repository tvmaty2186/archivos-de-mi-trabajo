package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfww {
    private final String zza;
    private final String zzb;

    private zzfww(String str, String str2) {
        this.zza = str;
        this.zzb = str2;
    }

    public static zzfww zza(String str, String str2) {
        zzfyx.zzc(str, "Name is null or empty");
        zzfyx.zzc(str2, "Version is null or empty");
        return new zzfww(str, str2);
    }

    public final String zzb() {
        return this.zza;
    }

    public final String zzc() {
        return this.zzb;
    }
}
