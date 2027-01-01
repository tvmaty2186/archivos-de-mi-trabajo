package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzikj extends zzihc implements zziij {
    private static final zzikj zzc;
    private zzihk zza = zzihc.zzbD();
    private zzihk zzb = zzihc.zzbD();

    static {
        zzikj zzikjVar = new zzikj();
        zzc = zzikjVar;
        zzihc.zzbv(zzikj.class, zzikjVar);
    }

    private zzikj() {
    }

    public static zzikj zzc(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzikj) zzihc.zzbW(zzc, bArr, zzigmVar);
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0002\u0000\u0000\u0001\u0003\u0002\u0000\u0002\u0000\u0001\u0016\u0003\u0016", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzikj();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zziki(bArr);
    }
}
