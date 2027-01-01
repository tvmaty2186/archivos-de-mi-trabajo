package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhxe extends zzihc implements zziij {
    private static final zzhxe zzb;
    private int zza;

    static {
        zzhxe zzhxeVar = new zzhxe();
        zzb = zzhxeVar;
        zzihc.zzbv(zzhxe.class, zzhxeVar);
    }

    private zzhxe() {
    }

    public static zzhxe zzb(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhxe) zzihc.zzbU(zzb, zzifxVar, zzigmVar);
    }

    public static zzhxe zzc() {
        return zzb;
    }

    public final int zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzb, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u000b", new Object[]{"zza"});
        }
        if (iOrdinal == 3) {
            return new zzhxe();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhxd(bArr);
    }
}
