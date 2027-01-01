package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzva extends zzacz implements zzaeg {
    private static final zzva zzb;
    private zzvd zze;

    static {
        zzva zzvaVar = new zzva();
        zzb = zzvaVar;
        zzacz.zzaF(zzva.class, zzvaVar);
    }

    private zzva() {
    }

    public static zzuz zza() {
        return (zzuz) zzb.zzau();
    }

    public static zzva zzd(zzaby zzabyVar, zzacm zzacmVar) throws zzadi {
        return (zzva) zzacz.zzaw(zzb, zzabyVar, zzacmVar);
    }

    public static /* synthetic */ void zzf(zzva zzvaVar, zzvd zzvdVar) {
        zzvdVar.getClass();
        zzvaVar.zze = zzvdVar;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\t", new Object[]{"zze"});
        }
        if (i3 == 3) {
            return new zzva();
        }
        zzuy zzuyVar = null;
        if (i3 == 4) {
            return new zzuz(zzuyVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzvd zze() {
        zzvd zzvdVar = this.zze;
        return zzvdVar == null ? zzvd.zzd() : zzvdVar;
    }
}
