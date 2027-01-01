package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzaym extends zzihc implements zziij {
    private static final zzaym zzc;
    private int zza;
    private int zzb;

    static {
        zzaym zzaymVar = new zzaym();
        zzc = zzaymVar;
        zzihc.zzbv(zzaym.class, zzaymVar);
    }

    private zzaym() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzc, "\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001᠌\u0000", new Object[]{"zza", "zzb", zzayp.zza});
        }
        if (iOrdinal == 3) {
            return new zzaym();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzayl(bArr);
    }
}
