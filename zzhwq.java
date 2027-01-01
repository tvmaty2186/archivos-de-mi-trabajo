package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhwq extends zzihc implements zziij {
    private static final zzhwq zzd;
    private int zza;
    private int zzb;
    private int zzc;

    static {
        zzhwq zzhwqVar = new zzhwq();
        zzd = zzhwqVar;
        zzihc.zzbv(zzhwq.class, zzhwqVar);
    }

    private zzhwq() {
    }

    public static zzhwp zzd() {
        return (zzhwp) zzd.zzbn();
    }

    public static zzhwq zze() {
        return zzd;
    }

    public final zzhuy zza() {
        zzhuy zzhuyVarZzb = zzhuy.zzb(this.zza);
        return zzhuyVarZzb == null ? zzhuy.UNRECOGNIZED : zzhuyVarZzb;
    }

    public final zzhuy zzb() {
        zzhuy zzhuyVarZzb = zzhuy.zzb(this.zzb);
        return zzhuyVarZzb == null ? zzhuy.UNRECOGNIZED : zzhuyVarZzb;
    }

    public final int zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\u0004", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzhwq();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwp(bArr);
    }

    public final /* synthetic */ void zzg(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    public final /* synthetic */ void zzh(zzhuy zzhuyVar) {
        this.zzb = zzhuyVar.zza();
    }

    public final /* synthetic */ void zzi(int i2) {
        this.zzc = i2;
    }
}
