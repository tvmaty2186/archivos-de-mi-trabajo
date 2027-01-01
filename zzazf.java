package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzazf extends zzihc implements zziij {
    private static final zzazf zzd;
    private int zza;
    private long zzb = -1;
    private int zzc = 1000;

    static {
        zzazf zzazfVar = new zzazf();
        zzd = zzazfVar;
        zzihc.zzbv(zzazf.class, zzazfVar);
    }

    private zzazf() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzd, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဂ\u0000\u0002᠌\u0001", new Object[]{"zza", "zzb", "zzc", zzazu.zza});
        }
        if (iOrdinal == 3) {
            return new zzazf();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzaze(bArr);
    }
}
