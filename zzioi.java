package com.google.android.gms.internal.ads;

/* JADX INFO: compiled from: r8-map-id-bd4a31892fbdbe939c4ebab33a50183a3f883141f91cae5a3481bba362052f54 */
/* JADX INFO: loaded from: classes6.dex */
public final class zzioi extends zzihc implements zziij {
    private static final zzioi zze;
    private int zza;
    private String zzb = "";
    private int zzc;
    private int zzd;

    static {
        zzioi zzioiVar = new zzioi();
        zze = zzioiVar;
        zzihc.zzbv(zzioi.class, zzioiVar);
    }

    private zzioi() {
    }

    @Override // com.google.android.gms.internal.ads.zzihc
    public final Object zzde(zzihb zzihbVar, Object obj, Object obj2) {
        int iOrdinal = zzihbVar.ordinal();
        if (iOrdinal == 2) {
            return zzihc.zzbx(zze, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001ဈ\u0000\u0002᠌\u0001\u0003င\u0002", new Object[]{"zza", "zzb", "zzc", zziol.zza, "zzd"});
        }
        if (iOrdinal == 3) {
            return new zzioi();
        }
        byte[] bArr = null;
        if (iOrdinal != 4) {
            return null;
        }
        return new zzioh(bArr);
    }
}
