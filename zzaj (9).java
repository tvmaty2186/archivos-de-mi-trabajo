package com.google.android.gms.internal.pal;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaj extends zzacz implements zzaeg {
    private static final zzaj zzb;
    private int zze;
    private zzaby zzf;
    private zzaby zzg;

    static {
        zzaj zzajVar = new zzaj();
        zzb = zzajVar;
        zzacz.zzaF(zzaj.class, zzajVar);
    }

    private zzaj() {
        zzaby zzabyVar = zzaby.zzb;
        this.zzf = zzabyVar;
        this.zzg = zzabyVar;
    }

    public static zzai zza() {
        return (zzai) zzb.zzau();
    }

    public static /* synthetic */ void zzd(zzaj zzajVar, zzaby zzabyVar) {
        zzajVar.zze |= 1;
        zzajVar.zzf = zzabyVar;
    }

    public static /* synthetic */ void zze(zzaj zzajVar, zzaby zzabyVar) {
        zzajVar.zze |= 2;
        zzajVar.zzg = zzabyVar;
    }

    @Override // com.google.android.gms.internal.pal.zzacz
    public final Object zzb(int i2, Object obj, Object obj2) {
        int i3 = i2 - 1;
        if (i3 == 0) {
            return (byte) 1;
        }
        if (i3 == 2) {
            return zzacz.zzaE(zzb, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ည\u0000\u0002ည\u0001", new Object[]{"zze", "zzf", "zzg"});
        }
        if (i3 == 3) {
            return new zzaj();
        }
        zzq zzqVar = null;
        if (i3 == 4) {
            return new zzai(zzqVar);
        }
        if (i3 != 5) {
            return null;
        }
        return zzb;
    }
}
