package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhun extends zzihc implements zziij {
    private static final zzhun zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        zzhun zzhunVar = new zzhun();
        zzd = zzhunVar;
        zzihc.zzbv(zzhun.class, zzhunVar);
    }

    private zzhun() {
    }

    public static zzhum zzb() {
        return (zzhum) zzd.zzbn();
    }

    public static zzhun zzc() {
        return zzd;
    }

    public final zzhuy zza() {
        zzhuy zzhuyVarZzb = zzhuy.zzb(this.zza);
        return zzhuyVarZzb == null ? zzhuy.UNRECOGNIZED : zzhuyVarZzb;
    }

    public final /* synthetic */ void zzd(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhun();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhum(bArr);
    }

    public final int zzg() {
        int i2 = this.zzb;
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
        int i2 = this.zzc;
        int i3 = 2;
        if (i2 != 0) {
            if (i2 != 1) {
                i3 = i2 != 2 ? 0 : 4;
            } else {
                i3 = 3;
            }
        }
        if (i3 == 0) {
            return 1;
        }
        return i3;
    }

    public final /* synthetic */ void zzi(int i2) {
        this.zzb = i2 - 2;
    }

    public final /* synthetic */ void zzj(int i2) {
        this.zzc = i2 - 2;
    }
}
