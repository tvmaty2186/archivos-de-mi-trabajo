package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzimo extends zzihc implements zziij {
    private static final zzimo zzf;
    private int zza;
    private String zzb = "";
    private zziho zzc = zzihc.zzbN();
    private zziho zzd = zzihc.zzbN();
    private String zze = "";

    static {
        zzimo zzimoVar = new zzimo();
        zzf = zzimoVar;
        zzihc.zzbv(zzimo.class, zzimoVar);
    }

    private zzimo() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzf, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0002\u0000\u0001ဈ\u0000\u0002\u001a\u0003\u001a\u0004ဈ\u0001", new Object[]{"zza", "zzb", "zzc", "zzd", "zze"});
        }
        if (iOrdinal == 3) {
            return new zzimo();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzimn(bArr);
    }
}
