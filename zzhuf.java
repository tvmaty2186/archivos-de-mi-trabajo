package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhuf extends zzihc implements zziij {
    private static final zzhuf zzc;
    private int zza;
    private int zzb;

    static {
        zzhuf zzhufVar = new zzhuf();
        zzc = zzhufVar;
        zzihc.zzbv(zzhuf.class, zzhufVar);
    }

    private zzhuf() {
    }

    public static zzhuf zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhuf) zzihc.zzbU(zzc, zzifxVar, zzigmVar);
    }

    public static zzhue zzd() {
        return (zzhue) zzc.zzbn();
    }

    public final int zza() {
        return this.zza;
    }

    public final int zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u000b\u0002\u000b", new Object[]{"zzb", "zza"});
        }
        if (iOrdinal == 3) {
            return new zzhuf();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhue(bArr);
    }

    public final /* synthetic */ void zze(int i2) {
        this.zza = i2;
    }
}
