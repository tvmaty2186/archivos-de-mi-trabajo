package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public class zzblb {
    private final String zza;
    private final Object zzb;
    private final int zzc;

    public zzblb(String str, Object obj, int i2) {
        this.zza = str;
        this.zzb = obj;
        this.zzc = i2;
    }

    public static zzblb zza(String str, boolean z) {
        return new zzblb(str, Boolean.valueOf(z), 1);
    }

    public static zzblb zzb(String str, long j) {
        return new zzblb(str, Long.valueOf(j), 2);
    }

    public static zzblb zzc(String str, double d) {
        return new zzblb(str, Double.valueOf(d), 3);
    }

    public static zzblb zzd(String str, String str2) {
        return new zzblb("gad:dynamite_module:experiment_id", "", 4);
    }

    public final Object zze() {
        zzbmi zzbmiVarZza = zzbmk.zza();
        if (zzbmiVarZza == null) {
            if (zzbmk.zzb() != null) {
                zzbmk.zzb().zza();
            }
            return this.zzb;
        }
        int i2 = this.zzc - 1;
        if (i2 == 0) {
            return zzbmiVarZza.zza(this.zza, ((Boolean) this.zzb).booleanValue());
        }
        if (i2 == 1) {
            return zzbmiVarZza.zzb(this.zza, ((Long) this.zzb).longValue());
        }
        String str = this.zza;
        return i2 != 2 ? zzbmiVarZza.zzd(str, (String) this.zzb) : zzbmiVarZza.zzc(str, ((Double) this.zzb).doubleValue());
    }
}
