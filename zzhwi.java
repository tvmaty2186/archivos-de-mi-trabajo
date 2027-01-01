package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhwi extends zzihc implements zziij {
    private static final zzhwi zzb;
    private int zza;

    static {
        zzhwi zzhwiVar = new zzhwi();
        zzb = zzhwiVar;
        zzihc.zzbv(zzhwi.class, zzhwiVar);
    }

    private zzhwi() {
    }

    public static zzhwh zzb() {
        return (zzhwh) zzb.zzbn();
    }

    public static zzhwi zzc() {
        return zzb;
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
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\f", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new zzhwi();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhwh(bArr);
    }
}
