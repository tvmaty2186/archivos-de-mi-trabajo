package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzbev extends zzihc implements zziij {
    private static final zzbev zze;
    private int zza;
    private zzbfc zzb;
    private zzifx zzc;
    private zzifx zzd;

    static {
        zzbev zzbevVar = new zzbev();
        zze = zzbevVar;
        zzihc.zzbv(zzbev.class, zzbevVar);
    }

    private zzbev() {
        zzifx zzifxVar = zzifx.zza;
        this.zzc = zzifxVar;
        this.zzd = zzifxVar;
    }

    public static zzbev zzd(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzbev) zzihc.zzbU(zze, zzifxVar, zzigmVar);
    }

    public static zzbev zze(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzbev) zzihc.zzbW(zze, bArr, zzigmVar);
    }

    public final zzbfc zza() {
        zzbfc zzbfcVar = this.zzb;
        return zzbfcVar == null ? zzbfc.zzj() : zzbfcVar;
    }

    public final zzifx zzb() {
        return this.zzc;
    }

    public final zzifx zzc() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0004\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဉ\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzbev();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzbeu(bArr);
    }
}
