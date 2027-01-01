package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zziod extends zzihc implements zziij {
    private static final zziod zzj;
    private int zza;
    private zzinm zzh;
    private String zzb = "";
    private String zzc = "";
    private zziho zzd = zzihc.zzbN();
    private zziho zze = zzihc.zzbN();
    private zziho zzf = zzihc.zzbN();
    private int zzg = -1;
    private String zzi = "";

    static {
        zziod zziodVar = new zziod();
        zzj = zziodVar;
        zzihc.zzbv(zziod.class, zziodVar);
    }

    private zziod() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zzj, "\u0001\b\u0000\u0001\u0001\n\b\u0000\u0003\u0000\u0001ဈ\u0001\u0002\u001b\u0003\u001b\u0004င\u0002\u0005ဈ\u0000\b\u001b\tဈ\u0004\nဉ\u0003", new Object[]{"zza", "zzc", "zzd", zzinq.class, "zze", zzinx.class, "zzg", "zzb", "zzf", zziok.class, "zzi", "zzh"});
        }
        if (iOrdinal == 3) {
            return new zziod();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzioc(bArr);
    }
}
