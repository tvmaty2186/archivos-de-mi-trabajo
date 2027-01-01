package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzikt extends zzihc implements zziij {
    private static final zzikt zze;
    private int zza;
    private int zzb;
    private long zzc;
    private zzifx zzd = zzifx.zza;

    static {
        zzikt zziktVar = new zzikt();
        zze = zziktVar;
        zzihc.zzbv(zzikt.class, zziktVar);
    }

    private zzikt() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ည\u0002", new Object[]{"zza", "zzb", zziks.zza, "zzc", "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzikt();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzikr(bArr);
    }
}
