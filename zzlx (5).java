package com.google.ads.interactivemedia.v3.internal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzlx {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzlx(String str, Object obj, int i2) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i2;
    }

    public static zzlx zza(String str, boolean z) {
        return new zzlx(str, Boolean.valueOf(z), 1);
    }

    public static zzlx zzb(String str, long j) {
        return new zzlx(str, Long.valueOf(j), 2);
    }

    public final Object zzc() {
        zzmc zzmcVarZza = zzme.zza();
        if (zzmcVarZza == null) {
            if (zzme.zzb() != null) {
                zzme.zzb().zza();
            }
            return this.zzb;
        }
        int i2 = this.zzc - 1;
        String str = this.zza;
        return i2 != 0 ? zzmcVarZza.zzb(str, ((Long) this.zzb).longValue()) : zzmcVarZza.zza(str, ((Boolean) this.zzb).booleanValue());
    }
}
