package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzry extends zzacz implements zzaeg {
    private static final zzry zzb;
    private zzse zze;
    private zzus zzf;

    static {
        zzry zzryVar = new zzry();
        zzb = zzryVar;
        zzacz.zzaF(zzry.class, zzryVar);
    }

    private zzry() {
    }

    public static zzrx zza() {
        return (zzrx) zzb.zzau();
    }

    public static zzry zzd(zzaby zzabyVar, zzacm zzacmVar) throws zzadi {
        return (zzry) zzacz.zzaw(zzb, zzabyVar, zzacmVar);
    }

    public static /* synthetic */ void zzg(zzry zzryVar, zzse zzseVar) {
        zzseVar.getClass();
        zzryVar.zze = zzseVar;
    }

    public static /* synthetic */ void zzh(zzry zzryVar, zzus zzusVar) {
        zzusVar.getClass();
        zzryVar.zzf = zzusVar;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\t\u0002\t", new Object[]{"zze", "zzf"});
        }
        if (i3 == 3) {
            return new zzry();
        }
        zzrw zzrwVar = null;
        if (i3 == 4) {
            return new zzrx(zzrwVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }

    public final zzse zze() {
        zzse zzseVar = this.zze;
        return zzseVar == null ? zzse.zze() : zzseVar;
    }

    public final zzus zzf() {
        zzus zzusVar = this.zzf;
        return zzusVar == null ? zzus.zze() : zzusVar;
    }
}
