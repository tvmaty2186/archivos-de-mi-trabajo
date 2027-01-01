package com.google.android.gms.internal.pal;

import defpackage.zg0;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzkk {
    private final zzvt zza;

    private zzkk(zzvt zzvtVar) {
        this.zza = zzvtVar;
    }

    public static zzkk zzd(String str, byte[] bArr, int i2) {
        int i3;
        zzvs zzvsVarZza = zzvt.zza();
        zzvsVarZza.zza(str);
        zzvsVarZza.zzb(zzaby.zzn(bArr));
        int i4 = i2 - 1;
        if (i4 != 0) {
            i3 = i4 != 1 ? 5 : 4;
        } else {
            i3 = 3;
        }
        zzvsVarZza.zzc(i3);
        return new zzkk((zzvt) zzvsVarZza.zzan());
    }

    public final String zza() {
        return this.zza.zzf();
    }

    public final byte[] zzb() {
        return this.zza.zze().zzt();
    }

    public final int zzc() {
        int iZzi = this.zza.zzi() - 2;
        int i2 = 1;
        if (iZzi != 1) {
            i2 = 2;
            if (iZzi != 2) {
                i2 = 3;
                if (iZzi != 3) {
                    if (iZzi == 4) {
                        return 4;
                    }
                    zg0.p("Unknown output prefix type");
                    return 0;
                }
            }
        }
        return i2;
    }
}
