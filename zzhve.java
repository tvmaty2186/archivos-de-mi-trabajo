package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhve extends zzihc implements zziij {
    private static final zzhve zzc;
    private int zza;
    private int zzb;

    static {
        zzhve zzhveVar = new zzhve();
        zzc = zzhveVar;
        zzihc.zzbv(zzhve.class, zzhveVar);
    }

    private zzhve() {
    }

    public static zzhvd zzc() {
        return (zzhvd) zzc.zzbn();
    }

    public static zzhve zzd() {
        return zzc;
    }

    public final zzhuy zza() {
        zzhuy zzhuyVarZzb = zzhuy.zzb(this.zza);
        return zzhuyVarZzb == null ? zzhuy.UNRECOGNIZED : zzhuyVarZzb;
    }

    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\f\u0002\u000b", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzhve();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhvd(bArr);
    }

    public final /* synthetic */ void zze(zzhuy zzhuyVar) {
        this.zza = zzhuyVar.zza();
    }

    public final /* synthetic */ void zzg(int i2) {
        this.zzb = i2;
    }
}
