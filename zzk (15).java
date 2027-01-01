package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzk extends zzacz implements zzaeg {
    private static final zzk zzb;
    private int zze;
    private int zzf = 2;

    static {
        zzk zzkVar = new zzk();
        zzb = zzkVar;
        zzacz.zzaF(zzk.class, zzkVar);
    }

    private zzk() {
    }

    public static zzk zzc() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0001\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001bဌ\u0000", new Object[]{"zze", "zzf", zzm.zza});
        }
        if (i3 == 3) {
            return new zzk();
        }
        zzg zzgVar = null;
        if (i3 == 4) {
            return new zzj(zzgVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final int zzd() {
        int iZza = zzn.zza(this.zzf);
        if (iZza == 0) {
            return 3;
        }
        return iZza;
    }
}
