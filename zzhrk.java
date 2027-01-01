package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhrk {
    public static final zzhrk zza = new zzhrk("SHA1");
    public static final zzhrk zzb = new zzhrk("SHA224");
    public static final zzhrk zzc = new zzhrk("SHA256");
    public static final zzhrk zzd = new zzhrk("SHA384");
    public static final zzhrk zze = new zzhrk("SHA512");
    private final String zzf;

    private zzhrk(String str) {
        this.zzf = str;
    }

    public final String toString() {
        return this.zzf;
    }
}
