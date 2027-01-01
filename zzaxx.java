package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaxx extends zzihc implements zziij {
    private static final zzaxx zzc;
    private int zza;
    private int zzb = 2;

    static {
        zzaxx zzaxxVar = new zzaxx();
        zzc = zzaxxVar;
        zzihc.zzbv(zzaxx.class, zzaxxVar);
    }

    private zzaxx() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0004\u0001\u0000\u0001\u001b\u001b\u0001\u0000\u0000\u0000\u001b᠌\u0000", new Object[]{"zza", "zzb", zzaxy.zza});
        }
        if (iOrdinal == 3) {
            return new zzaxx();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzaxw(bArr);
    }
}
