package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbej extends zzihc implements zziij {
    private static final zzbej zze;
    private int zza;
    private int zzb;
    private String zzc = "";
    private zzihk zzd = zzihc.zzbD();

    static {
        zzbej zzbejVar = new zzbej();
        zze = zzbejVar;
        zzihc.zzbv(zzbej.class, zzbejVar);
    }

    private zzbej() {
    }

    public static zzbei zza() {
        return (zzbei) zze.zzbn();
    }

    public final /* synthetic */ void zzc(int i2) {
        this.zzb = 15;
        this.zza |= 1;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0001\u0000\u0001ဌ\u0000\u0002ለ\u0001\u0003'", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzbej();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzbei(bArr);
    }
}
