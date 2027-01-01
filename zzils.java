package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzils extends zzihc implements zziij {
    private static final zzils zze;
    private int zza;
    private int zzb;
    private zzifx zzc;
    private zzifx zzd;

    static {
        zzils zzilsVar = new zzils();
        zze = zzilsVar;
        zzihc.zzbv(zzils.class, zzilsVar);
    }

    private zzils() {
        zzifx zzifxVar = zzifx.zza;
        this.zzc = zzifxVar;
        this.zzd = zzifxVar;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001င\u0000\u0002ည\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzils();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzilr(bArr);
    }
}
