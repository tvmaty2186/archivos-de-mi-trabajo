package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzto extends zzacz implements zzaeg {
    private static final zzto zzb;

    static {
        zzto zztoVar = new zzto();
        zzb = zztoVar;
        zzacz.zzaF(zzto.class, zztoVar);
    }

    private zzto() {
    }

    public static zzto zzc() {
        return zzb;
    }

    public static zzto zzd(zzaby zzabyVar, zzacm zzacmVar) throws zzadi {
        return (zzto) zzacz.zzaw(zzb, zzabyVar, zzacmVar);
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        zztm zztmVar = null;
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0000", null);
        }
        if (i3 == 3) {
            return new zzto();
        }
        if (i3 == 4) {
            return new zztn(zztmVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
