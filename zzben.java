package com.google.android.gms.internal.ads;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzben extends zzihc implements zziij {
    private static final zzben zzd;
    private int zza;
    private zzbey zzb;
    private zzihk zzc = zzihc.zzbD();

    static {
        zzben zzbenVar = new zzben();
        zzd = zzbenVar;
        zzihc.zzbv(zzben.class, zzbenVar);
    }

    private zzben() {
    }

    public static zzben zzc(byte[] bArr, zzigm zzigmVar) throws zzihu {
        return (zzben) zzihc.zzbW(zzd, bArr, zzigmVar);
    }

    public final zzbey zza() {
        zzbey zzbeyVar = this.zzb;
        return zzbeyVar == null ? zzbey.zze() : zzbeyVar;
    }

    public final List zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0004\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဉ\u0000\u0002'", new Object[]{"zza", "zzb", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzben();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzbem(bArr);
    }
}
