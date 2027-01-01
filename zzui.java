package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzui extends zzacz implements zzaeg {
    private static final zzui zzb;
    private int zze;
    private int zzf;
    private zzaby zzg = zzaby.zzb;

    static {
        zzui zzuiVar = new zzui();
        zzb = zzuiVar;
        zzacz.zzaF(zzui.class, zzuiVar);
    }

    private zzui() {
    }

    public static zzuh zza() {
        return (zzuh) zzb.zzau();
    }

    public static zzui zzd() {
        return zzb;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0003\u0000\u0000\u0001\u000b\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u000b\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzui();
        }
        zzug zzugVar = null;
        if (i3 == 4) {
            return new zzuh(zzugVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzaby zze() {
        return this.zzg;
    }

    public final int zzg() {
        int i2 = this.zze;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 == 2) {
                i3 = 4;
            } else if (i2 == 3) {
                i3 = 5;
            } else if (i2 != 4) {
                i3 = i2 != 5 ? 0 : 7;
            } else {
                i3 = 6;
            }
        }
        if (i3 == 0) {
            return 1;
        }
        return i3;
    }

    public final int zzh() {
        int iZzb = zzum.zzb(this.zzf);
        if (iZzb == 0) {
            return 1;
        }
        return iZzb;
    }
}
