package com.google.android.gms.internal.ads;

import defpackage.zu5;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzgsw {
    private final zzgic zza;
    private final zzgff zzb;

    public zzgsw(zzgff zzgffVar, zzgic zzgicVar) {
        this.zza = zzgicVar;
        this.zzb = zzgffVar;
    }

    public final zzgsu zza(int i2) {
        return new zzgsu(i2, this.zzb, this.zza);
    }

    public final void zzb(int i2) {
        this.zza.zzb(i2 - 1, -1L, null, null);
    }

    public final void zzc(int i2, String str) {
        this.zza.zzb(i2 - 1, -1L, null, str);
    }

    public final void zzd(int i2, Throwable th) {
        this.zza.zzb(i2 - 1, -1L, th, null);
    }

    public final zu5 zze(int i2, zu5 zu5Var) {
        zzgsu zzgsuVarZza = zza(i2);
        zzgsuVarZza.zza();
        zzheh.zzs(zu5Var, new zzgsv(this, zzgsuVarZza), zzhey.zza());
        return zu5Var;
    }

    public final void zzf(int i2, Runnable runnable) {
        zzgsu zzgsuVarZza = zza(i2);
        try {
            zzgsuVarZza.zza();
            runnable.run();
            zzgsuVarZza.zzc();
        } catch (Throwable th) {
            try {
                zzgsuVarZza.zzb(th);
                throw th;
            } catch (Throwable th2) {
                zzgsuVarZza.zzc();
                throw th2;
            }
        }
    }
}
