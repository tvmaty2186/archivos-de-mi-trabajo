package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzvg extends zzacz implements zzaeg {
    private static final zzvg zzb;
    private int zze;
    private zzvj zzf;
    private zzaby zzg = zzaby.zzb;

    static {
        zzvg zzvgVar = new zzvg();
        zzb = zzvgVar;
        zzacz.zzaF(zzvg.class, zzvgVar);
    }

    private zzvg() {
    }

    public static zzvf zzc() {
        return (zzvf) zzb.zzau();
    }

    public static zzvg zze(zzaby zzabyVar, zzacm zzacmVar) throws zzadi {
        return (zzvg) zzacz.zzaw(zzb, zzabyVar, zzacmVar);
    }

    public static /* synthetic */ void zzi(zzvg zzvgVar, zzvj zzvjVar) {
        zzvjVar.getClass();
        zzvgVar.zzf = zzvjVar;
    }

    public final int zza() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\u000b\u0002\t\u0003\n", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzvg();
        }
        zzve zzveVar = null;
        if (i3 == 4) {
            return new zzvf(zzveVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzvj zzf() {
        zzvj zzvjVar = this.zzf;
        return zzvjVar == null ? zzvj.zzf() : zzvjVar;
    }

    public final zzaby zzg() {
        return this.zzg;
    }

    public final boolean zzk() {
        return this.zzf != null;
    }
}
