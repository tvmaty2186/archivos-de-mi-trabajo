package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzhub extends zzihc implements zziij {
    private static final zzhub zzc;
    private int zza;
    private int zzb;

    static {
        zzhub zzhubVar = new zzhub();
        zzc = zzhubVar;
        zzihc.zzbv(zzhub.class, zzhubVar);
    }

    private zzhub() {
    }

    public static zzhub zzc(zzifx zzifxVar, zzigm zzigmVar) throws zzihu {
        return (zzhub) zzihc.zzbU(zzc, zzifxVar, zzigmVar);
    }

    public static zzhua zzd() {
        return (zzhua) zzc.zzbn();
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
            return zzihc.zzbx(zzc, "\u0000\u0002\u0000\u0000\u0002\u0003\u0002\u0000\u0000\u0000\u0002\u000b\u0003\u000b", new Object[]{"zza", "zzb"});
        }
        if (iOrdinal == 3) {
            return new zzhub();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzhua(bArr);
    }

    public final /* synthetic */ void zze(int i2) {
        this.zza = i2;
    }
}
