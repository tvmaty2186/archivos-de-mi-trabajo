package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhuj extends zzihc implements zziij {
    private static final zzhuj zza;

    static {
        zzhuj zzhujVar = new zzhuj();
        zza = zzhujVar;
        zzihc.zzbv(zzhuj.class, zzhujVar);
    }

    private zzhuj() {
    }

    public static zzhuj zza(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhuj) zzihc.zzbU(zza, zzifxVar, zzigmVar);
    }

    public static zzhuj zzb() {
        return zza;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        byte[] bArr = null;
        if (iOrdinal == 2) {
            return zzihc.zzbx(zza, "\u0000\u0000", null);
        }
        if (iOrdinal == 3) {
            return new zzhuj();
        }
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhui(bArr);
    }
}
