package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzwg extends zzacz implements zzaeg {
    private static final zzwg zzb;
    private int zze;
    private zzadf zzf = zzacz.zzaz();

    static {
        zzwg zzwgVar = new zzwg();
        zzb = zzwgVar;
        zzacz.zzaF(zzwg.class, zzwgVar);
    }

    private zzwg() {
    }

    public static zzwd zza() {
        return (zzwd) zzb.zzau();
    }

    public static /* synthetic */ void zze(zzwg zzwgVar, zzwf zzwfVar) {
        zzwfVar.getClass();
        zzadf zzadfVar = zzwgVar.zzf;
        if (!zzadfVar.zzc()) {
            zzwgVar.zzf = zzacz.zzaA(zzadfVar);
        }
        zzwgVar.zzf.add(zzwfVar);
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zze", "zzf", zzwf.class});
        }
        if (i3 == 3) {
            return new zzwg();
        }
        zzwc zzwcVar = null;
        if (i3 == 4) {
            return new zzwd(zzwcVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
