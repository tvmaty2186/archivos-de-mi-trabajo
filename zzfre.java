package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzfre extends zzihc implements zziij {
    private static final zzfre zzg;
    private long zza;
    private zzihk zzb = zzihc.zzbD();
    private zziho zzc = zzihc.zzbN();
    private zziho zzd = zzihc.zzbN();
    private zziho zze = zzihc.zzbN();
    private zziho zzf = zzihc.zzbN();

    static {
        zzfre zzfreVar = new zzfre();
        zzg = zzfreVar;
        zzihc.zzbv(zzfre.class, zzfreVar);
    }

    private zzfre() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzg, "\u0004\u0006\u0000\u0000\u0001\u0006\u0006\u0000\u0005\u0000\u0001\u0002\u0002,\u0003Ț\u0004Ț\u0005Ț\u0006Ț", new Object[]{"zza", "zzb", "zzc", "zzd", "zze", "zzf"});
        }
        if (iOrdinal == 3) {
            return new zzfre();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzfrd(bArr);
    }
}
