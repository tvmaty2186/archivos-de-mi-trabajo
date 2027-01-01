package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzimx extends zzihc implements zziij {
    private static final zzimx zzd;
    private int zza;
    private int zzb;
    private String zzc = "";

    static {
        zzimx zzimxVar = new zzimx();
        zzd = zzimxVar;
        zzihc.zzbv(zzimx.class, zzimxVar);
    }

    private zzimx() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001᠌\u0000\u0002ဈ\u0001", new Object[]{"zza", "zzb", zzimw.zza, "zzc"});
        }
        if (iOrdinal == 3) {
            return new zzimx();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzimv(bArr);
    }
}
