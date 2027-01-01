package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzieb extends zzihc implements zziij {
    private static final zzieb zzf;
    private int zza;
    private zzifx zzb = zzifx.zza;
    private String zzc = "";
    private zziho zzd = zzihc.zzbN();
    private boolean zze;

    static {
        zzieb zziebVar = new zzieb();
        zzf = zziebVar;
        zzihc.zzbv(zzieb.class, zziebVar);
    }

    private zzieb() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001ည\u0000\u0002\u001c\u0003ဇ\u0002\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzd", "zze", "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzieb();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zziea(bArr);
    }
}
