package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhfr extends zzihc implements zziij {
    private static final zzhfr zzd;
    private int zza;
    private long zzb;
    private int zzc;

    static {
        zzhfr zzhfrVar = new zzhfr();
        zzd = zzhfrVar;
        zzihc.zzbv(zzhfr.class, zzhfrVar);
    }

    private zzhfr() {
    }

    public static zzhfq zza() {
        return (zzhfq) zzd.zzbn();
    }

    public final /* synthetic */ void zzb(long j) {
        this.zza |= 1;
        this.zzb = j;
    }

    public final /* synthetic */ void zzd(int i2) {
        this.zzc = i2 - 1;
        this.zza |= 2;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", zzhfo.zza});
        }
        if (iOrdinal == 3) {
            return new zzhfr();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhfq(bArr);
    }
}
