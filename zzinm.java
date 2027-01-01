package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzinm extends zzihc implements zziij {
    private static final zzinm zzb;
    private zziho zza = zzihc.zzbN();

    static {
        zzinm zzinmVar = new zzinm();
        zzb = zzinmVar;
        zzihc.zzbv(zzinm.class, zzinmVar);
    }

    private zzinm() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzb, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zza", zzink.class});
        }
        if (iOrdinal == 3) {
            return new zzinm();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzinl(bArr);
    }
}
